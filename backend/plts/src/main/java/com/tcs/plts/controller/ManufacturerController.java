package com.tcs.plts.controller;

import com.tcs.plts.dto.*;
import com.tcs.plts.entity.*;
import com.tcs.plts.security.UserPrincipal;
import com.tcs.plts.service.ManufacturerService;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/v1/manufacturer")
public class ManufacturerController {

    private final ManufacturerService manufacturerService;

    public ManufacturerController(ManufacturerService manufacturerService) {
        this.manufacturerService = manufacturerService;
    }

    @GetMapping("/dashboard/metrics")
    public ResponseEntity<ApiResponse<Map<String, Object>>> getDashboardMetrics(@AuthenticationPrincipal UserPrincipal currentUser) {
        Long orgId = currentUser != null ? currentUser.getOrganizationId() : null;
        Map<String, Object> metrics = manufacturerService.getDashboardMetrics(orgId);
        return ResponseEntity.ok(ApiResponse.ok(metrics));
    }

    // Awarded POs
    @GetMapping("/purchase-orders")
    public ResponseEntity<ApiResponse<List<AwardedPurchaseOrder>>> getAwardedPOs(@AuthenticationPrincipal UserPrincipal currentUser) {
        Long orgId = currentUser != null ? currentUser.getOrganizationId() : null;
        return ResponseEntity.ok(ApiResponse.ok(manufacturerService.getAwardedPurchaseOrders(orgId)));
    }

    @PostMapping("/purchase-orders/{id}/accept")
    public ResponseEntity<ApiResponse<AwardedPurchaseOrder>> acceptPO(@PathVariable Long id, @AuthenticationPrincipal UserPrincipal currentUser) {
        Long orgId = currentUser != null ? currentUser.getOrganizationId() : null;
        AwardedPurchaseOrder po = manufacturerService.updatePOStatus(id, "ACCEPTED", orgId);
        return ResponseEntity.ok(ApiResponse.ok(po, "Purchase Order Accepted"));
    }

    @PostMapping("/purchase-orders/{id}/reject")
    public ResponseEntity<ApiResponse<AwardedPurchaseOrder>> rejectPO(@PathVariable Long id, @AuthenticationPrincipal UserPrincipal currentUser) {
        Long orgId = currentUser != null ? currentUser.getOrganizationId() : null;
        AwardedPurchaseOrder po = manufacturerService.updatePOStatus(id, "REJECTED", orgId);
        return ResponseEntity.ok(ApiResponse.ok(po, "Purchase Order Rejected"));
    }

    @PostMapping("/purchase-orders/{id}/generate-production-order")
    public ResponseEntity<ApiResponse<ProductionOrderDto>> generateOrderFromPO(@PathVariable Long id, @AuthenticationPrincipal UserPrincipal currentUser) {
        Long orgId = currentUser != null ? currentUser.getOrganizationId() : null;
        ProductionOrderDto created = manufacturerService.generateProductionOrderFromPO(id, orgId);
        return ResponseEntity.ok(ApiResponse.ok(created, "Production order generated from PO"));
    }

    // Production Orders
    @GetMapping("/production-orders")
    public ResponseEntity<ApiResponse<List<ProductionOrderDto>>> getProductionOrders(@AuthenticationPrincipal UserPrincipal currentUser) {
        Long orgId = currentUser != null ? currentUser.getOrganizationId() : null;
        List<ProductionOrderDto> orders = manufacturerService.getProductionOrders(orgId);
        return ResponseEntity.ok(ApiResponse.ok(orders));
    }

    @PostMapping("/production-orders")
    public ResponseEntity<ApiResponse<ProductionOrderDto>> createProductionOrder(
            @Valid @RequestBody CreateProductionOrderRequest request,
            @AuthenticationPrincipal UserPrincipal currentUser) {
        Long orgId = currentUser != null ? currentUser.getOrganizationId() : null;
        ProductionOrderDto created = manufacturerService.createProductionOrder(request, orgId);
        return ResponseEntity.ok(ApiResponse.ok(created, "Production order created successfully"));
    }

    @PatchMapping("/production-orders/{id}/status")
    public ResponseEntity<ApiResponse<ProductionOrderDto>> updateOrderStatus(
            @PathVariable Long id,
            @RequestBody Map<String, String> statusMap) {
        String status = statusMap.get("status");
        ProductionOrderDto updated = manufacturerService.updateOrderStatus(id, status);
        return ResponseEntity.ok(ApiResponse.ok(updated, "Order status updated to " + status));
    }

    // Raw Materials
    @GetMapping("/raw-materials")
    public ResponseEntity<ApiResponse<List<RawMaterial>>> getRawMaterials(@AuthenticationPrincipal UserPrincipal currentUser) {
        Long orgId = currentUser != null ? currentUser.getOrganizationId() : null;
        return ResponseEntity.ok(ApiResponse.ok(manufacturerService.getRawMaterials(orgId)));
    }

    // QA Requests
    @GetMapping("/qa-requests")
    public ResponseEntity<ApiResponse<List<QARequest>>> getQARequests(@AuthenticationPrincipal UserPrincipal currentUser) {
        Long orgId = currentUser != null ? currentUser.getOrganizationId() : null;
        return ResponseEntity.ok(ApiResponse.ok(manufacturerService.getQARequests(orgId)));
    }

    @PostMapping("/qa-requests")
    public ResponseEntity<ApiResponse<QARequest>> createQARequest(@RequestBody Map<String, Object> req, @AuthenticationPrincipal UserPrincipal currentUser) {
        Long orgId = currentUser != null ? currentUser.getOrganizationId() : null;
        Long batchId = Long.parseLong(req.get("batchId").toString());
        Long qaPartnerId = Long.parseLong(req.get("qaPartnerId").toString());
        String qaPartnerName = req.get("qaPartnerName").toString();

        QARequest created = manufacturerService.createQARequest(batchId, qaPartnerId, qaPartnerName, orgId);
        return ResponseEntity.ok(ApiResponse.ok(created, "QA Inspection request submitted"));
    }

    // Partner Network
    @GetMapping("/partner-network")
    public ResponseEntity<ApiResponse<List<PartnerNetwork>>> getPartnerNetwork(@AuthenticationPrincipal UserPrincipal currentUser) {
        Long orgId = currentUser != null ? currentUser.getOrganizationId() : null;
        return ResponseEntity.ok(ApiResponse.ok(manufacturerService.getPartnerNetwork(orgId)));
    }

    // Dispatch Center
    @GetMapping("/dispatch-orders")
    public ResponseEntity<ApiResponse<List<DispatchOrder>>> getDispatchOrders(@AuthenticationPrincipal UserPrincipal currentUser) {
        Long orgId = currentUser != null ? currentUser.getOrganizationId() : null;
        return ResponseEntity.ok(ApiResponse.ok(manufacturerService.getDispatchOrders(orgId)));
    }

    @PostMapping("/dispatch-orders")
    public ResponseEntity<ApiResponse<DispatchOrder>> createDispatchOrder(@RequestBody Map<String, Object> req, @AuthenticationPrincipal UserPrincipal currentUser) {
        Long orgId = currentUser != null ? currentUser.getOrganizationId() : null;
        Long batchId = Long.parseLong(req.get("batchId").toString());
        String destType = req.get("destinationType").toString();
        Long partnerId = Long.parseLong(req.get("partnerId").toString());
        String partnerName = req.get("partnerName").toString();
        String address = req.get("shippingAddress").toString();

        DispatchOrder dOrder = manufacturerService.createDispatchOrder(batchId, destType, partnerId, partnerName, address, orgId);
        return ResponseEntity.ok(ApiResponse.ok(dOrder, "Dispatch order created successfully"));
    }

    // Resources
    @GetMapping("/batches")
    public ResponseEntity<ApiResponse<List<BatchDto>>> getBatches() {
        return ResponseEntity.ok(ApiResponse.ok(manufacturerService.getProductBatches()));
    }

    @GetMapping("/qr-codes/{batchNumber}")
    public ResponseEntity<ApiResponse<QRCodeDto>> getQRCode(@PathVariable String batchNumber) {
        return ResponseEntity.ok(ApiResponse.ok(manufacturerService.getQRCodeByBatch(batchNumber)));
    }

    @GetMapping("/factories")
    public ResponseEntity<ApiResponse<List<FactoryDto>>> getFactories(@AuthenticationPrincipal UserPrincipal currentUser) {
        Long orgId = currentUser != null ? currentUser.getOrganizationId() : null;
        return ResponseEntity.ok(ApiResponse.ok(manufacturerService.getFactories(orgId)));
    }

    @GetMapping("/production-lines")
    public ResponseEntity<ApiResponse<List<ProductionLine>>> getProductionLines(@AuthenticationPrincipal UserPrincipal currentUser) {
        Long orgId = currentUser != null ? currentUser.getOrganizationId() : null;
        return ResponseEntity.ok(ApiResponse.ok(manufacturerService.getProductionLines(orgId)));
    }

    @GetMapping("/machines")
    public ResponseEntity<ApiResponse<List<MachineDto>>> getMachines() {
        return ResponseEntity.ok(ApiResponse.ok(manufacturerService.getMachines()));
    }

    @GetMapping("/operators")
    public ResponseEntity<ApiResponse<List<OperatorDto>>> getOperators() {
        return ResponseEntity.ok(ApiResponse.ok(manufacturerService.getOperators()));
    }
}
