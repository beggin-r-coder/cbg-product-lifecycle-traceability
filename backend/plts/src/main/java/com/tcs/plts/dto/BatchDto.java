package com.tcs.plts.dto;

import java.time.LocalDateTime;

public class BatchDto {

    private Long id;
    private String batchNumber;
    private Long productionOrderId;
    private String orderNumber;
    private String productName;
    private Integer quantity;
    private LocalDateTime productionDate;
    private String manufacturerName;
    private String factoryLocation;
    private String status;
    private QRCodeDto qrCode;

    public BatchDto() {}

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public String getBatchNumber() { return batchNumber; }
    public void setBatchNumber(String batchNumber) { this.batchNumber = batchNumber; }

    public Long getProductionOrderId() { return productionOrderId; }
    public void setProductionOrderId(Long productionOrderId) { this.productionOrderId = productionOrderId; }

    public String getOrderNumber() { return orderNumber; }
    public void setOrderNumber(String orderNumber) { this.orderNumber = orderNumber; }

    public String getProductName() { return productName; }
    public void setProductName(String productName) { this.productName = productName; }

    public Integer getQuantity() { return quantity; }
    public void setQuantity(Integer quantity) { this.quantity = quantity; }

    public LocalDateTime getProductionDate() { return productionDate; }
    public void setProductionDate(LocalDateTime productionDate) { this.productionDate = productionDate; }

    public String getManufacturerName() { return manufacturerName; }
    public void setManufacturerName(String manufacturerName) { this.manufacturerName = manufacturerName; }

    public String getFactoryLocation() { return factoryLocation; }
    public void setFactoryLocation(String factoryLocation) { this.factoryLocation = factoryLocation; }

    public String getStatus() { return status; }
    public void setStatus(String status) { this.status = status; }

    public QRCodeDto getQrCode() { return qrCode; }
    public void setQrCode(QRCodeDto qrCode) { this.qrCode = qrCode; }

    public static BatchDtoBuilder builder() { return new BatchDtoBuilder(); }

    public static class BatchDtoBuilder {
        private BatchDto dto = new BatchDto();
        public BatchDtoBuilder id(Long id) { dto.setId(id); return this; }
        public BatchDtoBuilder batchNumber(String batchNumber) { dto.setBatchNumber(batchNumber); return this; }
        public BatchDtoBuilder productionOrderId(Long productionOrderId) { dto.setProductionOrderId(productionOrderId); return this; }
        public BatchDtoBuilder orderNumber(String orderNumber) { dto.setOrderNumber(orderNumber); return this; }
        public BatchDtoBuilder productName(String productName) { dto.setProductName(productName); return this; }
        public BatchDtoBuilder quantity(Integer quantity) { dto.setQuantity(quantity); return this; }
        public BatchDtoBuilder productionDate(LocalDateTime productionDate) { dto.setProductionDate(productionDate); return this; }
        public BatchDtoBuilder manufacturerName(String manufacturerName) { dto.setManufacturerName(manufacturerName); return this; }
        public BatchDtoBuilder factoryLocation(String factoryLocation) { dto.setFactoryLocation(factoryLocation); return this; }
        public BatchDtoBuilder status(String status) { dto.setStatus(status); return this; }
        public BatchDtoBuilder qrCode(QRCodeDto qrCode) { dto.setQrCode(qrCode); return this; }
        public BatchDto build() { return dto; }
    }
}
