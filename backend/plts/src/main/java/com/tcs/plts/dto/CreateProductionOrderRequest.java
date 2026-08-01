package com.tcs.plts.dto;

import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

public class CreateProductionOrderRequest {

    @NotBlank(message = "Product SKU or Name is required")
    private String productName;

    @NotNull(message = "Target Quantity is required")
    @Min(value = 1, message = "Target quantity must be at least 1")
    private Integer targetQuantity;

    private Long factoryId;
    private Long machineId;
    private Long operatorId;
    private String rawMaterialsAllocated;

    public CreateProductionOrderRequest() {}

    public String getProductName() { return productName; }
    public void setProductName(String productName) { this.productName = productName; }

    public Integer getTargetQuantity() { return targetQuantity; }
    public void setTargetQuantity(Integer targetQuantity) { this.targetQuantity = targetQuantity; }

    public Long getFactoryId() { return factoryId; }
    public void setFactoryId(Long factoryId) { this.factoryId = factoryId; }

    public Long getMachineId() { return machineId; }
    public void setMachineId(Long machineId) { this.machineId = machineId; }

    public Long getOperatorId() { return operatorId; }
    public void setOperatorId(Long operatorId) { this.operatorId = operatorId; }

    public String getRawMaterialsAllocated() { return rawMaterialsAllocated; }
    public void setRawMaterialsAllocated(String rawMaterialsAllocated) { this.rawMaterialsAllocated = rawMaterialsAllocated; }
}
