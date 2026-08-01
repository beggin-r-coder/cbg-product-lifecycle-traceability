package com.tcs.plts.entity;

import jakarta.persistence.*;

@Entity
@Table(name = "partner_networks")
public class PartnerNetwork extends BaseEntity {

    private Long partnerOrgId;
    private String partnerName;

    @Enumerated(EnumType.STRING)
    private PartnerType partnerType; // QA_COMPANY, LOGISTICS_COMPANY, WAREHOUSE_COMPANY

    private boolean isPreferred;
    private Double rating; // 1.0 to 5.0

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "organization_id")
    private Organization organization;

    public enum PartnerType {
        QA_COMPANY, LOGISTICS_COMPANY, WAREHOUSE_COMPANY
    }

    public PartnerNetwork() {}

    public Long getPartnerOrgId() { return partnerOrgId; }
    public void setPartnerOrgId(Long partnerOrgId) { this.partnerOrgId = partnerOrgId; }

    public String getPartnerName() { return partnerName; }
    public void setPartnerName(String partnerName) { this.partnerName = partnerName; }

    public PartnerType getPartnerType() { return partnerType; }
    public void setPartnerType(PartnerType partnerType) { this.partnerType = partnerType; }

    public boolean isPreferred() { return isPreferred; }
    public void setPreferred(boolean preferred) { isPreferred = preferred; }

    public Double getRating() { return rating; }
    public void setRating(Double rating) { this.rating = rating; }

    public Organization getOrganization() { return organization; }
    public void setOrganization(Organization organization) { this.organization = organization; }

    public static Builder builder() { return new Builder(); }

    public static class Builder {
        private PartnerNetwork pn = new PartnerNetwork();
        public Builder partnerOrgId(Long id) { pn.setPartnerOrgId(id); return this; }
        public Builder partnerName(String name) { pn.setPartnerName(name); return this; }
        public Builder partnerType(PartnerType type) { pn.setPartnerType(type); return this; }
        public Builder isPreferred(boolean pref) { pn.setPreferred(pref); return this; }
        public Builder rating(Double rating) { pn.setRating(rating); return this; }
        public Builder organization(Organization org) { pn.setOrganization(org); return this; }
        public PartnerNetwork build() { return pn; }
    }
}
