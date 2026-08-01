package com.tcs.plts.config;

import com.tcs.plts.entity.*;
import com.tcs.plts.repository.*;
import org.springframework.boot.CommandLineRunner;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Component;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.util.Arrays;
import java.util.HashSet;
import java.util.List;

@Component
public class DataInitializer implements CommandLineRunner {

    private final RoleRepository roleRepository;
    private final UserRepository userRepository;
    private final OrganizationRepository orgRepository;
    private final FactoryRepository factoryRepository;
    private final ProductionLineRepository productionLineRepository;
    private final MachineRepository machineRepository;
    private final OperatorRepository operatorRepository;
    private final ProductRepository productRepository;
    private final ProductionOrderRepository orderRepository;
    private final ProductBatchRepository batchRepository;
    private final QRCodeRepository qrCodeRepository;
    private final AwardedPurchaseOrderRepository awardedPORepository;
    private final RawMaterialRepository rawMaterialRepository;
    private final QARequestRepository qaRequestRepository;
    private final PartnerNetworkRepository partnerNetworkRepository;
    private final DispatchOrderRepository dispatchOrderRepository;
    private final PasswordEncoder passwordEncoder;

    public DataInitializer(RoleRepository roleRepository,
                           UserRepository userRepository,
                           OrganizationRepository orgRepository,
                           FactoryRepository factoryRepository,
                           ProductionLineRepository productionLineRepository,
                           MachineRepository machineRepository,
                           OperatorRepository operatorRepository,
                           ProductRepository productRepository,
                           ProductionOrderRepository orderRepository,
                           ProductBatchRepository batchRepository,
                           QRCodeRepository qrCodeRepository,
                           AwardedPurchaseOrderRepository awardedPORepository,
                           RawMaterialRepository rawMaterialRepository,
                           QARequestRepository qaRequestRepository,
                           PartnerNetworkRepository partnerNetworkRepository,
                           DispatchOrderRepository dispatchOrderRepository,
                           PasswordEncoder passwordEncoder) {
        this.roleRepository = roleRepository;
        this.userRepository = userRepository;
        this.orgRepository = orgRepository;
        this.factoryRepository = factoryRepository;
        this.productionLineRepository = productionLineRepository;
        this.machineRepository = machineRepository;
        this.operatorRepository = operatorRepository;
        this.productRepository = productRepository;
        this.orderRepository = orderRepository;
        this.batchRepository = batchRepository;
        this.qrCodeRepository = qrCodeRepository;
        this.awardedPORepository = awardedPORepository;
        this.rawMaterialRepository = rawMaterialRepository;
        this.qaRequestRepository = qaRequestRepository;
        this.partnerNetworkRepository = partnerNetworkRepository;
        this.dispatchOrderRepository = dispatchOrderRepository;
        this.passwordEncoder = passwordEncoder;
    }

    @Override
    @Transactional
    public void run(String... args) throws Exception {
        if (roleRepository.count() == 0) {
            Arrays.stream(RoleName.values()).forEach(roleName -> {
                roleRepository.save(new Role(null, roleName, "Role for " + roleName.name()));
            });
        }

        if (userRepository.count() == 0) {
            Organization org = Organization.builder()
                    .name("SupplyVerse Global Enterprises")
                    .email("admin@supplyverse.com")
                    .phone("+1-800-555-0199")
                    .organizationType("MANUFACTURER")
                    .industry("AUTOMOTIVE")
                    .country("United States")
                    .state("California")
                    .city("San Jose")
                    .address("100 Tech Enterprise Way, Suite 400")
                    .postalCode("95110")
                    .gstNumber("GSTIN-992019-US-CAL")
                    .registrationNumber("REG-88392019-CA")
                    .status(Organization.OrgStatus.APPROVED)
                    .build();
            org = orgRepository.save(org);

            Role superAdminRole = roleRepository.findByName(RoleName.SUPER_ADMIN).orElseThrow();
            Role mfgRole = roleRepository.findByName(RoleName.MANUFACTURER).orElseThrow();
            Role ownerRole = roleRepository.findByName(RoleName.COMPANY_OWNER).orElseThrow();

            User admin = User.builder()
                    .fullName("Enterprise Super Admin")
                    .email("admin@supplyverse.com")
                    .password(passwordEncoder.encode("Admin@1234"))
                    .phone("+1-800-555-0199")
                    .enabled(true)
                    .emailVerified(true)
                    .organization(org)
                    .roles(new HashSet<>(List.of(superAdminRole, ownerRole, mfgRole)))
                    .build();
            userRepository.save(admin);

            User mfgUser = User.builder()
                    .fullName("Sarah Jenkins (Mfg Lead)")
                    .email("manufacturer@supplyverse.com")
                    .password(passwordEncoder.encode("Mfg@1234"))
                    .phone("+1-800-555-0188")
                    .enabled(true)
                    .emailVerified(true)
                    .organization(org)
                    .roles(new HashSet<>(List.of(mfgRole)))
                    .build();
            userRepository.save(mfgUser);

            Factory factory = Factory.builder()
                    .name("San Jose Smart MegaFactory 01")
                    .factoryCode("FAC-SJ-01")
                    .location("San Jose Industrial Zone, California")
                    .city("San Jose")
                    .country("USA")
                    .capacity("100,000 Units/Month")
                    .organization(org)
                    .status("ACTIVE")
                    .build();
            factory = factoryRepository.save(factory);

            ProductionLine line1 = ProductionLine.builder()
                    .name("Line 01 - ECU Surface Mount Line")
                    .lineCode("LINE-SJ-01")
                    .factory(factory)
                    .capacity("3,000 Units/Day")
                    .status("ACTIVE")
                    .shift("MORNING")
                    .organization(org)
                    .build();
            productionLineRepository.save(line1);

            Machine machine1 = Machine.builder()
                    .name("High-Precision CNC Milling Station A1")
                    .serialNumber("SN-CNC-88391")
                    .modelNumber("DMG-MORI-500")
                    .machineType("CNC_MILLING")
                    .factory(factory)
                    .status("ONLINE")
                    .build();

            Machine machine2 = Machine.builder()
                    .name("Robotic Automated Assembly Arm Line 4")
                    .serialNumber("SN-ARM-99402")
                    .modelNumber("KUKA-KR1000")
                    .machineType("ASSEMBLY")
                    .factory(factory)
                    .status("IN_PRODUCTION")
                    .build();

            machineRepository.saveAll(List.of(machine1, machine2));

            Operator op1 = Operator.builder()
                    .fullName("Alex Rivera")
                    .employeeId("EMP-7701")
                    .skillLevel("MASTER_TECHNICIAN")
                    .shift("MORNING")
                    .factory(factory)
                    .status("ACTIVE")
                    .build();

            Operator op2 = Operator.builder()
                    .fullName("David Chen")
                    .employeeId("EMP-7702")
                    .skillLevel("SENIOR")
                    .shift("EVENING")
                    .factory(factory)
                    .status("ACTIVE")
                    .build();

            operatorRepository.saveAll(List.of(op1, op2));

            Product p1 = Product.builder()
                    .name("Next-Gen Autonomous ECU Controller Unit")
                    .sku("SKU-ECU-9901")
                    .category("Automotive Electronics")
                    .description("High performance automotive ECU module with dual CAN bus")
                    .unitPrice(1250.00)
                    .organization(org)
                    .build();

            Product p2 = Product.builder()
                    .name("Titanium Alloy Brake Caliper Assembly")
                    .sku("SKU-BRK-4402")
                    .category("Chassis & Powertrain")
                    .description("Aerospace grade titanium brake caliper for high performance EVs")
                    .unitPrice(850.00)
                    .organization(org)
                    .build();

            productRepository.saveAll(List.of(p1, p2));

            // Awarded POs
            AwardedPurchaseOrder po1 = AwardedPurchaseOrder.builder()
                    .poNumber("PO-BUYER-2026-9901")
                    .buyerOrgId(201L)
                    .buyerOrgName("Tesla Motors Global")
                    .totalAmount(625000.00)
                    .status(AwardedPurchaseOrder.POStatus.AWARDED)
                    .contractRef("CONTRACT-2026-TSLA-09")
                    .attachments("spec_sheet.pdf, delivery_schedule.pdf")
                    .targetDeliveryDate(LocalDateTime.now().plusDays(15))
                    .organization(org)
                    .build();

            AwardedPurchaseOrder po2 = AwardedPurchaseOrder.builder()
                    .poNumber("PO-BUYER-2026-9902")
                    .buyerOrgId(202L)
                    .buyerOrgName("Ford Mobility Corp")
                    .totalAmount(425000.00)
                    .status(AwardedPurchaseOrder.POStatus.ACCEPTED)
                    .contractRef("CONTRACT-2026-FORD-12")
                    .attachments("po_clause.pdf")
                    .targetDeliveryDate(LocalDateTime.now().plusDays(20))
                    .organization(org)
                    .build();

            awardedPORepository.saveAll(List.of(po1, po2));

            // Raw Materials
            RawMaterial rm1 = RawMaterial.builder()
                    .materialCode("RAW-SILICON-400")
                    .name("High-Purity Silicon Semiconductor Wafers")
                    .category("Semiconductors")
                    .supplierName("TSMC Supply Global")
                    .totalQuantity(5000.0)
                    .reservedQuantity(1200.0)
                    .availableQuantity(3800.0)
                    .reorderLevel(1000.0)
                    .unitOfMeasure("units")
                    .organization(org)
                    .build();

            RawMaterial rm2 = RawMaterial.builder()
                    .materialCode("RAW-TITANIUM-900")
                    .name("Aerospace Titanium Ingot Grade 5")
                    .category("Metals & Alloys")
                    .supplierName("Kobe Steel Global")
                    .totalQuantity(12000.0)
                    .reservedQuantity(4500.0)
                    .availableQuantity(7500.0)
                    .reorderLevel(2000.0)
                    .unitOfMeasure("kg")
                    .organization(org)
                    .build();

            rawMaterialRepository.saveAll(List.of(rm1, rm2));

            // Partner Network
            PartnerNetwork partner1 = PartnerNetwork.builder()
                    .partnerOrgId(301L)
                    .partnerName("TÜV SÜD Quality Labs")
                    .partnerType(PartnerNetwork.PartnerType.QA_COMPANY)
                    .isPreferred(true)
                    .rating(4.9)
                    .organization(org)
                    .build();

            PartnerNetwork partner2 = PartnerNetwork.builder()
                    .partnerOrgId(302L)
                    .partnerName("FedEx Supply Chain Logistics")
                    .partnerType(PartnerNetwork.PartnerType.LOGISTICS_COMPANY)
                    .isPreferred(true)
                    .rating(4.8)
                    .organization(org)
                    .build();

            PartnerNetwork partner3 = PartnerNetwork.builder()
                    .partnerOrgId(303L)
                    .partnerName("Prologis Smart Warehouse 04")
                    .partnerType(PartnerNetwork.PartnerType.WAREHOUSE_COMPANY)
                    .isPreferred(true)
                    .rating(4.9)
                    .organization(org)
                    .build();

            partnerNetworkRepository.saveAll(List.of(partner1, partner2, partner3));

            // Production Orders
            ProductionOrder order1 = ProductionOrder.builder()
                    .orderNumber("PO-2026-8801")
                    .product(p1)
                    .targetQuantity(500)
                    .completedQuantity(500)
                    .factory(factory)
                    .productionLine(line1)
                    .machine(machine1)
                    .operator(op1)
                    .organization(org)
                    .rawMaterialsAllocated("Silicon Chips 500u, Aluminum Casing 500u")
                    .status(ProductionOrder.OrderStatus.PRODUCTION_COMPLETED)
                    .startedAt(LocalDateTime.now().minusDays(2))
                    .completedAt(LocalDateTime.now().minusHours(4))
                    .build();

            ProductionOrder order2 = ProductionOrder.builder()
                    .orderNumber("PO-2026-8802")
                    .product(p2)
                    .targetQuantity(1000)
                    .completedQuantity(320)
                    .factory(factory)
                    .productionLine(line1)
                    .machine(machine2)
                    .operator(op2)
                    .organization(org)
                    .rawMaterialsAllocated("Titanium Ingot 1200kg, Hydraulic Seals 1000u")
                    .status(ProductionOrder.OrderStatus.PRODUCTION_STARTED)
                    .startedAt(LocalDateTime.now().minusHours(10))
                    .build();

            orderRepository.saveAll(List.of(order1, order2));

            // Product Batch & QR
            String batchNum = "BATCH-8801-9921";
            ProductBatch batch = ProductBatch.builder()
                    .batchNumber(batchNum)
                    .productionOrder(order1)
                    .product(p1)
                    .quantity(500)
                    .productionDate(LocalDateTime.now().minusHours(4))
                    .manufacturerName(org.getName())
                    .factoryLocation(factory.getLocation())
                    .status(ProductBatch.BatchStatus.BATCH_GENERATED)
                    .build();

            batch = batchRepository.save(batch);

            String qrPayloadJson = "{\"batchId\":\"BATCH-8801-9921\",\"productId\":\"SKU-ECU-9901\",\"manufacturer\":\"SupplyVerse Global Enterprises\",\"productionDate\":\"2026-08-01T10:00:00\",\"targetQuantity\":500}";

            QRCodeData qrData = QRCodeData.builder()
                    .qrCodeId("QR-" + batchNum)
                    .productBatch(batch)
                    .batchNumber(batchNum)
                    .productId(p1.getSku())
                    .manufacturerName(org.getName())
                    .productionDate(batch.getProductionDate())
                    .payloadJson(qrPayloadJson)
                    .build();

            qrCodeRepository.save(qrData);
            batch.setQrCode(qrData);

            // QA Request
            QARequest qaReq = QARequest.builder()
                    .requestNumber("QA-REQ-9901")
                    .productBatch(batch)
                    .qaPartnerId(301L)
                    .qaPartnerName("TÜV SÜD Quality Labs")
                    .status(QARequest.QAStatus.PASSED)
                    .inspectionNotes("Zero defects detected. Complies with ISO 9001 and IATF 16949.")
                    .certificateUrl("https://cdn.supplyverse.com/certs/tuv_9901.pdf")
                    .organization(org)
                    .build();
            qaRequestRepository.save(qaReq);

            // Dispatch Order
            DispatchOrder dOrder = DispatchOrder.builder()
                    .dispatchNumber("DISP-9901-SJ")
                    .productBatch(batch)
                    .destinationType("LOGISTICS")
                    .partnerOrgId(302L)
                    .partnerName("FedEx Supply Chain Logistics")
                    .shippingAddress("Tesla Fremont MegaFactory Gate 4, California")
                    .carrierTrackingNumber("TRK-FEDEX-99201928")
                    .status(DispatchOrder.DispatchStatus.IN_TRANSIT)
                    .organization(org)
                    .build();
            dispatchOrderRepository.save(dOrder);
        }
    }
}
