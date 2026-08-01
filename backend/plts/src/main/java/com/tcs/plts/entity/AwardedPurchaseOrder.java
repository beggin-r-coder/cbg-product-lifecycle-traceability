package com.tcs.plts.entity;

import jakarta.persistence.*;
import java.time.LocalDateTime;

@Entity
@Table(name = "awarded_purchase_orders")
public class AwardedPurchaseOrder extends BaseEntity {

    @Column(nullable = false, unique = true)
    private String poNumber;

    private Long buyerOrgId;
    private String buyerOrgName;

    private Double totalAmount;

    @Enumerated(EnumType.STRING)
    private POStatus status = POStatus.AWARDED;

    private String contractRef;
    private String attachments;

    private LocalDateTime targetDeliveryDate;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "organization_id")
    private Organization organization;

    public enum POStatus {
        AWARDED, ACCEPTED, REJECTED, CLARIFICATION_REQUESTED, IN_PRODUCTION, FULFILLED
    }

    public AwardedPurchaseOrder() {}

    public String getPoNumber() { return poNumber; }
    public void setPoNumber(String poNumber) { this.poNumber = poNumber; }

    public Long getBuyerOrgId() { return buyerOrgId; }
    public void setBuyerOrgId(Long buyerOrgId) { this.buyerOrgId = buyerOrgId; }

    public String getBuyerOrgName() { return buyerOrgName; }
    public void setBuyerOrgName(String buyerOrgName) { this.buyerOrgName = buyerOrgName; }

    public Double getTotalAmount() { return totalAmount; }
    public void setTotalAmount(Double totalAmount) { this.totalAmount = totalAmount; }

    public POStatus getStatus() { return status; }
    public void setStatus(POStatus status) { this.status = status; }

    public String getContractRef() { return contractRef; }
    public void setContractRef(String contractRef) { this.contractRef = contractRef; }

    public String getAttachments() { return attachments; }
    public void setAttachments(String attachments) { this.attachments = attachments; }

    public LocalDateTime getTargetDeliveryDate() { return targetDeliveryDate; }
    public void setTargetDeliveryDate(LocalDateTime targetDeliveryDate) { this.targetDeliveryDate = targetDeliveryDate; }

    public Organization getOrganization() { return organization; }
    public void setOrganization(Organization organization) { this.organization = organization; }

    public static Builder builder() { return new Builder(); }

    public static class Builder {
        private AwardedPurchaseOrder po = new AwardedPurchaseOrder();
        public Builder poNumber(String num) { po.setPoNumber(num); return this; }
        public Builder buyerOrgId(Long id) { po.setBuyerOrgId(id); return this; }
        public Builder buyerOrgName(String name) { po.setBuyerOrgName(name); return this; }
        public Builder totalAmount(Double amt) { po.setTotalAmount(amt); return this; }
        public Builder status(POStatus status) { po.setStatus(status); return this; }
        public Builder contractRef(String ref) { po.setContractRef(ref); return this; }
        public Builder attachments(String att) { po.setAttachments(att); return this; }
        public Builder targetDeliveryDate(LocalDateTime date) { po.setTargetDeliveryDate(date); return this; }
        public Builder organization(Organization org) { po.setOrganization(org); return this; }
        public AwardedPurchaseOrder build() { return po; }
    }
}
