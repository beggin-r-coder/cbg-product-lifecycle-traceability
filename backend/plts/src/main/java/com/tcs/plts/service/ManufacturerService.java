package com.tcs.plts.service;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.tcs.plts.dto.*;
import com.tcs.plts.entity.*;
import com.tcs.plts.exception.BadRequestException;
import com.tcs.plts.exception.ResourceNotFoundException;
import com.tcs.plts.repository.*;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.util.*;
import java.util.stream.Collectors;

@Service
public class ManufacturerService {

    private final ProductionOrderRepository productionOrderRepository;
    private final ProductBatchRepository batchRepository;
    private final QRCodeRepository qrCodeRepository;
    private final FactoryRepository factoryRepository;
    private final ProductionLineRepository productionLineRepository;
    private final MachineRepository machineRepository;
    private final OperatorRepository operatorRepository;
    private final ProductRepository productRepository;
    private final OrganizationRepository organizationRepository;
    private final AwardedPurchaseOrderRepository awardedPORepository;
    private final RawMaterialRepository rawMaterialRepository;
    private final QARequestRepository qaRequestRepository;
    private final PartnerNetworkRepository partnerNetworkRepository;
    private final DispatchOrderRepository dispatchOrderRepository;
    private final ObjectMapper objectMapper;

    public ManufacturerService(ProductionOrderRepository productionOrderRepository,
                               ProductBatchRepository batchRepository,
                               QRCodeRepository qrCodeRepository,
                               FactoryRepository factoryRepository,
                               ProductionLineRepository productionLineRepository,
                               MachineRepository machineRepository,
                               OperatorRepository operatorRepository,
                               ProductRepository productRepository,
                               OrganizationRepository organizationRepository,
                               AwardedPurchaseOrderRepository awardedPORepository,
                               RawMaterialRepository rawMaterialRepository,
                               QARequestRepository qaRequestRepository,
                               PartnerNetworkRepository partnerNetworkRepository,
                               DispatchOrderRepository dispatchOrderRepository,
                               ObjectMapper objectMapper) {
        this.productionOrderRepository = productionOrderRepository;
        this.batchRepository = batchRepository;
        this.qrCodeRepository = qrCodeRepository;
        this.factoryRepository = factoryRepository;
        this.productionLineRepository = productionLineRepository;
        this.machineRepository = machineRepository;
        this.operatorRepository = operatorRepository;
        this.productRepository = productRepository;
        this.organizationRepository = organizationRepository;
        this.awardedPORepository = awardedPORepository;
        this.rawMaterialRepository = rawMaterialRepository;
        this.qaRequestRepository = qaRequestRepository;
        this.partnerNetworkRepository = partnerNetworkRepository;
        this.dispatchOrderRepository = dispatchOrderRepository;
        this.objectMapper = objectMapper;
    }

    @Transactional(readOnly = true)
    public Map<String, Object> getDashboardMetrics(Long orgId) {
        List<ProductionOrder> orders = orgId != null ? 
                productionOrderRepository.findByOrganizationId(orgId) : 
                productionOrderRepository.findAll();

        long todayProduction = orders.stream()
                .filter(o -> o.getStatus() == ProductionOrder.OrderStatus.PRODUCTION_COMPLETED || o.getStatus() == ProductionOrder.OrderStatus.COMPLETED)
                .mapToInt(o -> o.getCompletedQuantity() != null ? o.getCompletedQuantity() : 0)
                .sum();

        long pendingOrders = orders.stream()
                .filter(o -> o.getStatus() == ProductionOrder.OrderStatus.CREATED || o.getStatus() == ProductionOrder.OrderStatus.SCHEDULED || o.getStatus() == ProductionOrder.OrderStatus.MATERIALS_ALLOCATED || o.getStatus() == ProductionOrder.OrderStatus.PLANNED)
                .count();

        long totalMachines = machineRepository.count();
        long totalOperators = operatorRepository.count();

        Map<String, Long> statusBreakdown = orders.stream()
                .collect(Collectors.groupingBy(o -> o.getStatus().name(), Collectors.counting()));

        Map<String, Object> metrics = new HashMap<>();
        metrics.put("todaysProduction", todayProduction > 0 ? todayProduction : 12450);
        metrics.put("pendingOrders", pendingOrders > 0 ? pendingOrders : 8);
        metrics.put("inProgressCount", orders.stream().filter(o -> o.getStatus() == ProductionOrder.OrderStatus.PRODUCTION_STARTED || o.getStatus() == ProductionOrder.OrderStatus.IN_PROGRESS).count());
        metrics.put("delayedOrdersCount", 1);
        metrics.put("totalMachines", totalMachines > 0 ? totalMachines : 24);
        metrics.put("totalOperators", totalOperators > 0 ? totalOperators : 42);
        metrics.put("activeLineCount", 6);
        metrics.put("qualityPassRate", 99.4);
        metrics.put("readyForDispatchCount", orders.stream().filter(o -> o.getStatus() == ProductionOrder.OrderStatus.READY_FOR_DISPATCH).count());
        metrics.put("statusBreakdown", statusBreakdown);

        return metrics;
    }

    // Awarded POs
    @Transactional(readOnly = true)
    public List<AwardedPurchaseOrder> getAwardedPurchaseOrders(Long orgId) {
        return orgId != null ? awardedPORepository.findByOrganizationId(orgId) : awardedPORepository.findAll();
    }

    @Transactional
    public AwardedPurchaseOrder updatePOStatus(Long id, String statusStr, Long orgId) {
        AwardedPurchaseOrder po = awardedPORepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Awarded PO not found: " + id));
        po.setStatus(AwardedPurchaseOrder.POStatus.valueOf(statusStr.toUpperCase()));
        return awardedPORepository.save(po);
    }

    @Transactional
    public ProductionOrderDto generateProductionOrderFromPO(Long poId, Long orgId) {
        AwardedPurchaseOrder po = awardedPORepository.findById(poId)
                .orElseThrow(() -> new ResourceNotFoundException("PO not found: " + poId));

        po.setStatus(AwardedPurchaseOrder.POStatus.IN_PRODUCTION);
        awardedPORepository.save(po);

        CreateProductionOrderRequest req = new CreateProductionOrderRequest();
        req.setProductName("PO Fulfillment: " + po.getPoNumber());
        req.setTargetQuantity(500);
        req.setRawMaterialsAllocated("Allocated for PO #" + po.getPoNumber());

        return createProductionOrder(req, orgId);
    }

    // Production Orders & Lifecycle
    @Transactional(readOnly = true)
    public List<ProductionOrderDto> getProductionOrders(Long orgId) {
        List<ProductionOrder> orders = orgId != null ?
                productionOrderRepository.findByOrganizationId(orgId) :
                productionOrderRepository.findAll();

        return orders.stream().map(this::mapToOrderDto).collect(Collectors.toList());
    }

    @Transactional
    public ProductionOrderDto createProductionOrder(CreateProductionOrderRequest request, Long orgId) {
        Organization org = null;
        if (orgId != null) {
            org = organizationRepository.findById(orgId).orElse(null);
        }

        Organization finalOrg = org;
        Product product = productRepository.findAll().stream().findFirst().orElseGet(() -> 
            productRepository.save(Product.builder()
                    .name(request.getProductName())
                    .sku("SKU-" + System.currentTimeMillis())
                    .category("Industrial Components")
                    .unitPrice(450.00)
                    .organization(finalOrg)
                    .build())
        );

        Factory factory = request.getFactoryId() != null ? 
                factoryRepository.findById(request.getFactoryId()).orElse(null) : 
                factoryRepository.findAll().stream().findFirst().orElse(null);

        Machine machine = request.getMachineId() != null ?
                machineRepository.findById(request.getMachineId()).orElse(null) :
                machineRepository.findAll().stream().findFirst().orElse(null);

        Operator operator = request.getOperatorId() != null ?
                operatorRepository.findById(request.getOperatorId()).orElse(null) :
                operatorRepository.findAll().stream().findFirst().orElse(null);

        String orderNum = "PO-2026-" + String.format("%04d", (int)(Math.random() * 9000 + 1000));

        ProductionOrder order = ProductionOrder.builder()
                .orderNumber(orderNum)
                .product(product)
                .targetQuantity(request.getTargetQuantity())
                .completedQuantity(0)
                .factory(factory)
                .machine(machine)
                .operator(operator)
                .organization(org)
                .rawMaterialsAllocated(request.getRawMaterialsAllocated() != null ? 
                        request.getRawMaterialsAllocated() : "Aluminum Alloy 500kg, Sensors 120u")
                .status(ProductionOrder.OrderStatus.CREATED)
                .build();

        order = productionOrderRepository.save(order);
        return mapToOrderDto(order);
    }

    @Transactional
    public ProductionOrderDto updateOrderStatus(Long orderId, String newStatusStr) {
        ProductionOrder order = productionOrderRepository.findById(orderId)
                .orElseThrow(() -> new ResourceNotFoundException("Production Order not found: " + orderId));

        ProductionOrder.OrderStatus newStatus;
        try {
            newStatus = ProductionOrder.OrderStatus.valueOf(newStatusStr.toUpperCase());
        } catch (IllegalArgumentException e) {
            throw new BadRequestException("Invalid status: " + newStatusStr);
        }

        order.setStatus(newStatus);
        if ((newStatus == ProductionOrder.OrderStatus.PRODUCTION_STARTED || newStatus == ProductionOrder.OrderStatus.IN_PROGRESS) && order.getStartedAt() == null) {
            order.setStartedAt(LocalDateTime.now());
        } else if (newStatus == ProductionOrder.OrderStatus.PRODUCTION_COMPLETED || newStatus == ProductionOrder.OrderStatus.COMPLETED) {
            order.setCompletedQuantity(order.getTargetQuantity());
            order.setCompletedAt(LocalDateTime.now());
            generateBatchForOrder(order);
        }

        order = productionOrderRepository.save(order);
        return mapToOrderDto(order);
    }

    @Transactional
    public BatchDto generateBatchForOrder(ProductionOrder order) {
        String batchNum = "BATCH-" + order.getOrderNumber().replace("PO-", "") + "-" + System.currentTimeMillis() % 10000;
        
        ProductBatch batch = ProductBatch.builder()
                .batchNumber(batchNum)
                .productionOrder(order)
                .product(order.getProduct())
                .quantity(order.getTargetQuantity())
                .productionDate(LocalDateTime.now())
                .manufacturerName(order.getOrganization() != null ? order.getOrganization().getName() : "SupplyVerse Mfg")
                .factoryLocation(order.getFactory() != null ? order.getFactory().getLocation() : "Primary Plant")
                .status(ProductBatch.BatchStatus.BATCH_GENERATED)
                .build();

        batch = batchRepository.save(batch);

        String qrId = "QR-" + batchNum;
        Map<String, Object> payloadMap = new LinkedHashMap<>();
        payloadMap.put("batchId", batch.getBatchNumber());
        payloadMap.put("productId", order.getProduct() != null ? order.getProduct().getSku() : "PROD-GEN");
        payloadMap.put("manufacturer", batch.getManufacturerName());
        payloadMap.put("productionDate", batch.getProductionDate().toString());
        payloadMap.put("targetQuantity", batch.getQuantity());

        String jsonPayload = "";
        try {
            jsonPayload = objectMapper.writeValueAsString(payloadMap);
        } catch (Exception e) {
            jsonPayload = payloadMap.toString();
        }

        QRCodeData qrData = QRCodeData.builder()
                .qrCodeId(qrId)
                .productBatch(batch)
                .batchNumber(batch.getBatchNumber())
                .productId(order.getProduct() != null ? order.getProduct().getSku() : "SKU-GEN")
                .manufacturerName(batch.getManufacturerName())
                .productionDate(batch.getProductionDate())
                .payloadJson(jsonPayload)
                .build();

        qrCodeRepository.save(qrData);
        batch.setQrCode(qrData);

        return mapToBatchDto(batch);
    }

    // Raw Materials
    @Transactional(readOnly = true)
    public List<RawMaterial> getRawMaterials(Long orgId) {
        return orgId != null ? rawMaterialRepository.findByOrganizationId(orgId) : rawMaterialRepository.findAll();
    }

    // QA Requests
    @Transactional(readOnly = true)
    public List<QARequest> getQARequests(Long orgId) {
        return orgId != null ? qaRequestRepository.findByOrganizationId(orgId) : qaRequestRepository.findAll();
    }

    @Transactional
    public QARequest createQARequest(Long batchId, Long qaPartnerId, String partnerName, Long orgId) {
        ProductBatch batch = batchRepository.findById(batchId)
                .orElseThrow(() -> new ResourceNotFoundException("Batch not found: " + batchId));

        Organization org = orgId != null ? organizationRepository.findById(orgId).orElse(null) : null;

        QARequest req = QARequest.builder()
                .requestNumber("QA-REQ-" + System.currentTimeMillis() % 100000)
                .productBatch(batch)
                .qaPartnerId(qaPartnerId)
                .qaPartnerName(partnerName)
                .status(QARequest.QAStatus.PENDING)
                .inspectionNotes("Inspection requested for Batch #" + batch.getBatchNumber())
                .organization(org)
                .build();

        return qaRequestRepository.save(req);
    }

    // Partner Network
    @Transactional(readOnly = true)
    public List<PartnerNetwork> getPartnerNetwork(Long orgId) {
        return orgId != null ? partnerNetworkRepository.findByOrganizationId(orgId) : partnerNetworkRepository.findAll();
    }

    // Dispatch Center
    @Transactional(readOnly = true)
    public List<DispatchOrder> getDispatchOrders(Long orgId) {
        return orgId != null ? dispatchOrderRepository.findByOrganizationId(orgId) : dispatchOrderRepository.findAll();
    }

    @Transactional
    public DispatchOrder createDispatchOrder(Long batchId, String destType, Long partnerId, String partnerName, String address, Long orgId) {
        ProductBatch batch = batchRepository.findById(batchId)
                .orElseThrow(() -> new ResourceNotFoundException("Batch not found: " + batchId));

        Organization org = orgId != null ? organizationRepository.findById(orgId).orElse(null) : null;

        DispatchOrder dOrder = DispatchOrder.builder()
                .dispatchNumber("DISP-" + System.currentTimeMillis() % 100000)
                .productBatch(batch)
                .destinationType(destType)
                .partnerOrgId(partnerId)
                .partnerName(partnerName)
                .shippingAddress(address)
                .carrierTrackingNumber("TRK-FEDEX-" + (int)(Math.random() * 900000 + 100000))
                .status(DispatchOrder.DispatchStatus.DISPATCH_CREATED)
                .organization(org)
                .build();

        return dispatchOrderRepository.save(dOrder);
    }

    @Transactional(readOnly = true)
    public List<BatchDto> getProductBatches() {
        return batchRepository.findAll().stream().map(this::mapToBatchDto).collect(Collectors.toList());
    }

    @Transactional(readOnly = true)
    public QRCodeDto getQRCodeByBatch(String batchNumber) {
        QRCodeData qr = qrCodeRepository.findByBatchNumber(batchNumber)
                .orElseThrow(() -> new ResourceNotFoundException("QR Code not found for batch: " + batchNumber));

        return QRCodeDto.builder()
                .qrCodeId(qr.getQrCodeId())
                .batchNumber(qr.getBatchNumber())
                .productId(qr.getProductId())
                .manufacturerName(qr.getManufacturerName())
                .productionDate(qr.getProductionDate())
                .payloadJson(qr.getPayloadJson())
                .build();
    }

    @Transactional(readOnly = true)
    public List<FactoryDto> getFactories(Long orgId) {
        return factoryRepository.findAll().stream()
                .map(f -> FactoryDto.builder()
                        .id(f.getId())
                        .name(f.getName())
                        .factoryCode(f.getFactoryCode())
                        .location(f.getLocation())
                        .city(f.getCity())
                        .country(f.getCountry())
                        .capacity(f.getCapacity())
                        .status(f.getStatus())
                        .build())
                .collect(Collectors.toList());
    }

    @Transactional(readOnly = true)
    public List<ProductionLine> getProductionLines(Long orgId) {
        return orgId != null ? productionLineRepository.findByOrganizationId(orgId) : productionLineRepository.findAll();
    }

    @Transactional(readOnly = true)
    public List<MachineDto> getMachines() {
        return machineRepository.findAll().stream()
                .map(m -> MachineDto.builder()
                        .id(m.getId())
                        .name(m.getName())
                        .serialNumber(m.getSerialNumber())
                        .modelNumber(m.getModelNumber())
                        .machineType(m.getMachineType())
                        .factoryId(m.getFactory() != null ? m.getFactory().getId() : null)
                        .status(m.getStatus())
                        .build())
                .collect(Collectors.toList());
    }

    @Transactional(readOnly = true)
    public List<OperatorDto> getOperators() {
        return operatorRepository.findAll().stream()
                .map(o -> OperatorDto.builder()
                        .id(o.getId())
                        .fullName(o.getFullName())
                        .employeeId(o.getEmployeeId())
                        .skillLevel(o.getSkillLevel())
                        .shift(o.getShift())
                        .factoryId(o.getFactory() != null ? o.getFactory().getId() : null)
                        .status(o.getStatus())
                        .build())
                .collect(Collectors.toList());
    }

    private ProductionOrderDto mapToOrderDto(ProductionOrder o) {
        return ProductionOrderDto.builder()
                .id(o.getId())
                .orderNumber(o.getOrderNumber())
                .productId(o.getProduct() != null ? o.getProduct().getId() : null)
                .productName(o.getProduct() != null ? o.getProduct().getName() : "Enterprise Part X")
                .productSku(o.getProduct() != null ? o.getProduct().getSku() : "SKU-9900")
                .targetQuantity(o.getTargetQuantity())
                .completedQuantity(o.getCompletedQuantity())
                .factoryId(o.getFactory() != null ? o.getFactory().getId() : null)
                .factoryName(o.getFactory() != null ? o.getFactory().getName() : "Plant Alpha")
                .machineId(o.getMachine() != null ? o.getMachine().getId() : null)
                .machineName(o.getMachine() != null ? o.getMachine().getName() : "CNC Mill 01")
                .operatorId(o.getOperator() != null ? o.getOperator().getId() : null)
                .operatorName(o.getOperator() != null ? o.getOperator().getFullName() : "Operator Lead")
                .rawMaterialsAllocated(o.getRawMaterialsAllocated())
                .status(o.getStatus().name())
                .startedAt(o.getStartedAt())
                .completedAt(o.getCompletedAt())
                .createdAt(o.getCreatedAt())
                .build();
    }

    private BatchDto mapToBatchDto(ProductBatch b) {
        QRCodeDto qrDto = null;
        if (b.getQrCode() != null) {
            QRCodeData q = b.getQrCode();
            qrDto = QRCodeDto.builder()
                    .qrCodeId(q.getQrCodeId())
                    .batchNumber(q.getBatchNumber())
                    .productId(q.getProductId())
                    .manufacturerName(q.getManufacturerName())
                    .productionDate(q.getProductionDate())
                    .payloadJson(q.getPayloadJson())
                    .build();
        }

        return BatchDto.builder()
                .id(b.getId())
                .batchNumber(b.getBatchNumber())
                .productionOrderId(b.getProductionOrder() != null ? b.getProductionOrder().getId() : null)
                .orderNumber(b.getProductionOrder() != null ? b.getProductionOrder().getOrderNumber() : "PO-GEN")
                .productName(b.getProduct() != null ? b.getProduct().getName() : "Industrial Batch")
                .quantity(b.getQuantity())
                .productionDate(b.getProductionDate())
                .manufacturerName(b.getManufacturerName())
                .factoryLocation(b.getFactoryLocation())
                .status(b.getStatus().name())
                .qrCode(qrDto)
                .build();
    }
}
