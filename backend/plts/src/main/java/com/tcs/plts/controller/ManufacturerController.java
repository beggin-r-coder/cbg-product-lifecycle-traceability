package com.tcs.plts.controller;

import com.tcs.plts.dto.*;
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

    @GetMapping("/batches")
    public ResponseEntity<ApiResponse<List<BatchDto>>> getBatches() {
        List<BatchDto> batches = manufacturerService.getProductBatches();
        return ResponseEntity.ok(ApiResponse.ok(batches));
    }

    @GetMapping("/qr-codes/{batchNumber}")
    public ResponseEntity<ApiResponse<QRCodeDto>> getQRCode(@PathVariable String batchNumber) {
        QRCodeDto qrCode = manufacturerService.getQRCodeByBatch(batchNumber);
        return ResponseEntity.ok(ApiResponse.ok(qrCode));
    }

    @GetMapping("/factories")
    public ResponseEntity<ApiResponse<List<FactoryDto>>> getFactories(@AuthenticationPrincipal UserPrincipal currentUser) {
        Long orgId = currentUser != null ? currentUser.getOrganizationId() : null;
        List<FactoryDto> factories = manufacturerService.getFactories(orgId);
        return ResponseEntity.ok(ApiResponse.ok(factories));
    }

    @GetMapping("/machines")
    public ResponseEntity<ApiResponse<List<MachineDto>>> getMachines() {
        List<MachineDto> machines = manufacturerService.getMachines();
        return ResponseEntity.ok(ApiResponse.ok(machines));
    }

    @GetMapping("/operators")
    public ResponseEntity<ApiResponse<List<OperatorDto>>> getOperators() {
        List<OperatorDto> operators = manufacturerService.getOperators();
        return ResponseEntity.ok(ApiResponse.ok(operators));
    }
}
