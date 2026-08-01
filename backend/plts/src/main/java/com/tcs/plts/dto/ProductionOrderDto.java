package com.tcs.plts.dto;

import java.time.LocalDateTime;

public class ProductionOrderDto {

    private Long id;
    private String orderNumber;
    private Long productId;
    private String productName;
    private String productSku;
    private Integer targetQuantity;
    private Integer completedQuantity;
    private Long factoryId;
    private String factoryName;
    private Long machineId;
    private String machineName;
    private Long operatorId;
    private String operatorName;
    private String rawMaterialsAllocated;
    private String status;
    private LocalDateTime startedAt;
    private LocalDateTime completedAt;
    private LocalDateTime createdAt;

    public ProductionOrderDto() {}

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public String getOrderNumber() { return orderNumber; }
    public void setOrderNumber(String orderNumber) { this.orderNumber = orderNumber; }

    public Long getProductId() { return productId; }
    public void setProductId(Long productId) { this.productId = productId; }

    public String getProductName() { return productName; }
    public void setProductName(String productName) { this.productName = productName; }

    public String getProductSku() { return productSku; }
    public void setProductSku(String productSku) { this.productSku = productSku; }

    public Integer getTargetQuantity() { return targetQuantity; }
    public void setTargetQuantity(Integer targetQuantity) { this.targetQuantity = targetQuantity; }

    public Integer getCompletedQuantity() { return completedQuantity; }
    public void setCompletedQuantity(Integer completedQuantity) { this.completedQuantity = completedQuantity; }

    public Long getFactoryId() { return factoryId; }
    public void setFactoryId(Long factoryId) { this.factoryId = factoryId; }

    public String getFactoryName() { return factoryName; }
    public void setFactoryName(String factoryName) { this.factoryName = factoryName; }

    public Long getMachineId() { return machineId; }
    public void setMachineId(Long machineId) { this.machineId = machineId; }

    public String getMachineName() { return machineName; }
    public void setMachineName(String machineName) { this.machineName = machineName; }

    public Long getOperatorId() { return operatorId; }
    public void setOperatorId(Long operatorId) { this.operatorId = operatorId; }

    public String getOperatorName() { return operatorName; }
    public void setOperatorName(String operatorName) { this.operatorName = operatorName; }

    public String getRawMaterialsAllocated() { return rawMaterialsAllocated; }
    public void setRawMaterialsAllocated(String rawMaterialsAllocated) { this.rawMaterialsAllocated = rawMaterialsAllocated; }

    public String getStatus() { return status; }
    public void setStatus(String status) { this.status = status; }

    public LocalDateTime getStartedAt() { return startedAt; }
    public void setStartedAt(LocalDateTime startedAt) { this.startedAt = startedAt; }

    public LocalDateTime getCompletedAt() { return completedAt; }
    public void setCompletedAt(LocalDateTime completedAt) { this.completedAt = completedAt; }

    public LocalDateTime getCreatedAt() { return createdAt; }
    public void setCreatedAt(LocalDateTime createdAt) { this.createdAt = createdAt; }

    public static ProductionOrderDtoBuilder builder() {
        return new ProductionOrderDtoBuilder();
    }

    public static class ProductionOrderDtoBuilder {
        private ProductionOrderDto dto = new ProductionOrderDto();

        public ProductionOrderDtoBuilder id(Long id) { dto.setId(id); return this; }
        public ProductionOrderDtoBuilder orderNumber(String orderNumber) { dto.setOrderNumber(orderNumber); return this; }
        public ProductionOrderDtoBuilder productId(Long productId) { dto.setProductId(productId); return this; }
        public ProductionOrderDtoBuilder productName(String productName) { dto.setProductName(productName); return this; }
        public ProductionOrderDtoBuilder productSku(String productSku) { dto.setProductSku(productSku); return this; }
        public ProductionOrderDtoBuilder targetQuantity(Integer targetQuantity) { dto.setTargetQuantity(targetQuantity); return this; }
        public ProductionOrderDtoBuilder completedQuantity(Integer completedQuantity) { dto.setCompletedQuantity(completedQuantity); return this; }
        public ProductionOrderDtoBuilder factoryId(Long factoryId) { dto.setFactoryId(factoryId); return this; }
        public ProductionOrderDtoBuilder factoryName(String factoryName) { dto.setFactoryName(factoryName); return this; }
        public ProductionOrderDtoBuilder machineId(Long machineId) { dto.setMachineId(machineId); return this; }
        public ProductionOrderDtoBuilder machineName(String machineName) { dto.setMachineName(machineName); return this; }
        public ProductionOrderDtoBuilder operatorId(Long operatorId) { dto.setOperatorId(operatorId); return this; }
        public ProductionOrderDtoBuilder operatorName(String operatorName) { dto.setOperatorName(operatorName); return this; }
        public ProductionOrderDtoBuilder rawMaterialsAllocated(String rawMaterialsAllocated) { dto.setRawMaterialsAllocated(rawMaterialsAllocated); return this; }
        public ProductionOrderDtoBuilder status(String status) { dto.setStatus(status); return this; }
        public ProductionOrderDtoBuilder startedAt(LocalDateTime startedAt) { dto.setStartedAt(startedAt); return this; }
        public ProductionOrderDtoBuilder completedAt(LocalDateTime completedAt) { dto.setCompletedAt(completedAt); return this; }
        public ProductionOrderDtoBuilder createdAt(LocalDateTime createdAt) { dto.setCreatedAt(createdAt); return this; }

        public ProductionOrderDto build() { return dto; }
    }
}
