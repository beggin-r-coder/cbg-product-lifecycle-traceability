package com.tcs.plts.entity;

import jakarta.persistence.*;

@Entity
@Table(name = "dispatch_orders")
public class DispatchOrder extends BaseEntity {

    @Column(nullable = false, unique = true)
    private String dispatchNumber;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "batch_id")
    private ProductBatch productBatch;

    private String destinationType; // WAREHOUSE, LOGISTICS

    private Long partnerOrgId;
    private String partnerName;

    private String shippingAddress;
    private String carrierTrackingNumber;

    @Enumerated(EnumType.STRING)
    private DispatchStatus status = DispatchStatus.DISPATCH_CREATED;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "organization_id")
    private Organization organization;

    public enum DispatchStatus {
        DISPATCH_CREATED, PICKED_UP, IN_TRANSIT, DELIVERED
    }

    public DispatchOrder() {}

    public String getDispatchNumber() { return dispatchNumber; }
    public void setDispatchNumber(String dispatchNumber) { this.dispatchNumber = dispatchNumber; }

    public ProductBatch getProductBatch() { return productBatch; }
    public void setProductBatch(ProductBatch productBatch) { this.productBatch = productBatch; }

    public String getDestinationType() { return destinationType; }
    public void setDestinationType(String destinationType) { this.destinationType = destinationType; }

    public Long getPartnerOrgId() { return partnerOrgId; }
    public void setPartnerOrgId(Long partnerOrgId) { this.partnerOrgId = partnerOrgId; }

    public String getPartnerName() { return partnerName; }
    public void setPartnerName(String partnerName) { this.partnerName = partnerName; }

    public String getShippingAddress() { return shippingAddress; }
    public void setShippingAddress(String shippingAddress) { this.shippingAddress = shippingAddress; }

    public String getCarrierTrackingNumber() { return carrierTrackingNumber; }
    public void setCarrierTrackingNumber(String carrierTrackingNumber) { this.carrierTrackingNumber = carrierTrackingNumber; }

    public DispatchStatus getStatus() { return status; }
    public void setStatus(DispatchStatus status) { this.status = status; }

    public Organization getOrganization() { return organization; }
    public void setOrganization(Organization organization) { this.organization = organization; }

    public static Builder builder() { return new Builder(); }

    public static class Builder {
        private DispatchOrder doOrder = new DispatchOrder();
        public Builder dispatchNumber(String num) { doOrder.setDispatchNumber(num); return this; }
        public Builder productBatch(ProductBatch batch) { doOrder.setProductBatch(batch); return this; }
        public Builder destinationType(String dest) { doOrder.setDestinationType(dest); return this; }
        public Builder partnerOrgId(Long id) { doOrder.setPartnerOrgId(id); return this; }
        public Builder partnerName(String name) { doOrder.setPartnerName(name); return this; }
        public Builder shippingAddress(String addr) { doOrder.setShippingAddress(addr); return this; }
        public Builder carrierTrackingNumber(String trk) { doOrder.setCarrierTrackingNumber(trk); return this; }
        public Builder status(DispatchStatus status) { doOrder.setStatus(status); return this; }
        public Builder organization(Organization org) { doOrder.setOrganization(org); return this; }
        public DispatchOrder build() { return doOrder; }
    }
}
