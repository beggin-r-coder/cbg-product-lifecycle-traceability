package com.tcs.plts.dto;

import java.time.LocalDateTime;

public class QRCodeDto {

    private String qrCodeId;
    private String batchNumber;
    private String productId;
    private String manufacturerName;
    private LocalDateTime productionDate;
    private String payloadJson;

    public QRCodeDto() {}

    public String getQrCodeId() { return qrCodeId; }
    public void setQrCodeId(String qrCodeId) { this.qrCodeId = qrCodeId; }

    public String getBatchNumber() { return batchNumber; }
    public void setBatchNumber(String batchNumber) { this.batchNumber = batchNumber; }

    public String getProductId() { return productId; }
    public void setProductId(String productId) { this.productId = productId; }

    public String getManufacturerName() { return manufacturerName; }
    public void setManufacturerName(String manufacturerName) { this.manufacturerName = manufacturerName; }

    public LocalDateTime getProductionDate() { return productionDate; }
    public void setProductionDate(LocalDateTime productionDate) { this.productionDate = productionDate; }

    public String getPayloadJson() { return payloadJson; }
    public void setPayloadJson(String payloadJson) { this.payloadJson = payloadJson; }

    public static QRCodeDtoBuilder builder() { return new QRCodeDtoBuilder(); }

    public static class QRCodeDtoBuilder {
        private QRCodeDto dto = new QRCodeDto();
        public QRCodeDtoBuilder qrCodeId(String qrCodeId) { dto.setQrCodeId(qrCodeId); return this; }
        public QRCodeDtoBuilder batchNumber(String batchNumber) { dto.setBatchNumber(batchNumber); return this; }
        public QRCodeDtoBuilder productId(String productId) { dto.setProductId(productId); return this; }
        public QRCodeDtoBuilder manufacturerName(String manufacturerName) { dto.setManufacturerName(manufacturerName); return this; }
        public QRCodeDtoBuilder productionDate(LocalDateTime productionDate) { dto.setProductionDate(productionDate); return this; }
        public QRCodeDtoBuilder payloadJson(String payloadJson) { dto.setPayloadJson(payloadJson); return this; }
        public QRCodeDto build() { return dto; }
    }
}
