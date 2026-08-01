package com.tcs.plts.entity;

import jakarta.persistence.*;

import java.time.LocalDateTime;

@Entity
@Table(name = "qr_codes")
public class QRCodeData extends BaseEntity {

    @Column(nullable = false, unique = true)
    private String qrCodeId;

    @OneToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "batch_id")
    private ProductBatch productBatch;

    private String batchNumber;
    private String productId;
    private String manufacturerName;
    private LocalDateTime productionDate;

    @Column(length = 2000)
    private String payloadJson;

    public QRCodeData() {}

    public String getQrCodeId() { return qrCodeId; }
    public void setQrCodeId(String qrCodeId) { this.qrCodeId = qrCodeId; }

    public ProductBatch getProductBatch() { return productBatch; }
    public void setProductBatch(ProductBatch productBatch) { this.productBatch = productBatch; }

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

    public static QRCodeDataBuilder builder() { return new QRCodeDataBuilder(); }

    public static class QRCodeDataBuilder {
        private QRCodeData qr = new QRCodeData();
        public QRCodeDataBuilder qrCodeId(String id) { qr.setQrCodeId(id); return this; }
        public QRCodeDataBuilder productBatch(ProductBatch batch) { qr.setProductBatch(batch); return this; }
        public QRCodeDataBuilder batchNumber(String num) { qr.setBatchNumber(num); return this; }
        public QRCodeDataBuilder productId(String id) { qr.setProductId(id); return this; }
        public QRCodeDataBuilder manufacturerName(String name) { qr.setManufacturerName(name); return this; }
        public QRCodeDataBuilder productionDate(LocalDateTime dt) { qr.setProductionDate(dt); return this; }
        public QRCodeDataBuilder payloadJson(String json) { qr.setPayloadJson(json); return this; }
        public QRCodeData build() { return qr; }
    }
}
