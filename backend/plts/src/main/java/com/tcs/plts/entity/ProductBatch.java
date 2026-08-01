package com.tcs.plts.entity;

import jakarta.persistence.*;

import java.time.LocalDateTime;

@Entity
@Table(name = "product_batches")
public class ProductBatch extends BaseEntity {

    @Column(nullable = false, unique = true)
    private String batchNumber;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "production_order_id")
    private ProductionOrder productionOrder;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "product_id")
    private Product product;

    private Integer quantity;
    private LocalDateTime productionDate;

    private String manufacturerName;
    private String factoryLocation;

    @OneToOne(mappedBy = "productBatch", cascade = CascadeType.ALL, fetch = FetchType.LAZY)
    private QRCodeData qrCode;

    @Enumerated(EnumType.STRING)
    private BatchStatus status = BatchStatus.BATCH_GENERATED;

    public enum BatchStatus {
        BATCH_GENERATED, QA_PENDING, QA_APPROVED, IN_WAREHOUSE, IN_TRANSIT, DELIVERED
    }

    public ProductBatch() {}

    public String getBatchNumber() { return batchNumber; }
    public void setBatchNumber(String batchNumber) { this.batchNumber = batchNumber; }

    public ProductionOrder getProductionOrder() { return productionOrder; }
    public void setProductionOrder(ProductionOrder productionOrder) { this.productionOrder = productionOrder; }

    public Product getProduct() { return product; }
    public void setProduct(Product product) { this.product = product; }

    public Integer getQuantity() { return quantity; }
    public void setQuantity(Integer quantity) { this.quantity = quantity; }

    public LocalDateTime getProductionDate() { return productionDate; }
    public void setProductionDate(LocalDateTime productionDate) { this.productionDate = productionDate; }

    public String getManufacturerName() { return manufacturerName; }
    public void setManufacturerName(String manufacturerName) { this.manufacturerName = manufacturerName; }

    public String getFactoryLocation() { return factoryLocation; }
    public void setFactoryLocation(String factoryLocation) { this.factoryLocation = factoryLocation; }

    public QRCodeData getQrCode() { return qrCode; }
    public void setQrCode(QRCodeData qrCode) { this.qrCode = qrCode; }

    public BatchStatus getStatus() { return status; }
    public void setStatus(BatchStatus status) { this.status = status; }

    public static ProductBatchBuilder builder() { return new ProductBatchBuilder(); }

    public static class ProductBatchBuilder {
        private ProductBatch batch = new ProductBatch();
        public ProductBatchBuilder batchNumber(String num) { batch.setBatchNumber(num); return this; }
        public ProductBatchBuilder productionOrder(ProductionOrder po) { batch.setProductionOrder(po); return this; }
        public ProductBatchBuilder product(Product product) { batch.setProduct(product); return this; }
        public ProductBatchBuilder quantity(Integer qty) { batch.setQuantity(qty); return this; }
        public ProductBatchBuilder productionDate(LocalDateTime dt) { batch.setProductionDate(dt); return this; }
        public ProductBatchBuilder manufacturerName(String name) { batch.setManufacturerName(name); return this; }
        public ProductBatchBuilder factoryLocation(String loc) { batch.setFactoryLocation(loc); return this; }
        public ProductBatchBuilder status(BatchStatus status) { batch.setStatus(status); return this; }
        public ProductBatch build() { return batch; }
    }
}
