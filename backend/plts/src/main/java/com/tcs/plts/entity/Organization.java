package com.tcs.plts.entity;

import jakarta.persistence.*;

@Entity
@Table(name = "organizations")
public class Organization extends BaseEntity {

    @Column(nullable = false)
    private String name;

    @Column(nullable = false, unique = true)
    private String email;

    private String phone;
    private String organizationType;
    private String industry;
    private String country;
    private String state;
    private String city;
    private String address;
    private String postalCode;
    private String gstNumber;
    private String registrationNumber;
    private String logoUrl;
    private String website;

    @Enumerated(EnumType.STRING)
    private OrgStatus status = OrgStatus.APPROVED;

    public enum OrgStatus {
        PENDING_APPROVAL, APPROVED, REJECTED
    }

    public Organization() {}

    public String getName() { return name; }
    public void setName(String name) { this.name = name; }

    public String getEmail() { return email; }
    public void setEmail(String email) { this.email = email; }

    public String getPhone() { return phone; }
    public void setPhone(String phone) { this.phone = phone; }

    public String getOrganizationType() { return organizationType; }
    public void setOrganizationType(String organizationType) { this.organizationType = organizationType; }

    public String getIndustry() { return industry; }
    public void setIndustry(String industry) { this.industry = industry; }

    public String getCountry() { return country; }
    public void setCountry(String country) { this.country = country; }

    public String getState() { return state; }
    public void setState(String state) { this.state = state; }

    public String getCity() { return city; }
    public void setCity(String city) { this.city = city; }

    public String getAddress() { return address; }
    public void setAddress(String address) { this.address = address; }

    public String getPostalCode() { return postalCode; }
    public void setPostalCode(String postalCode) { this.postalCode = postalCode; }

    public String getGstNumber() { return gstNumber; }
    public void setGstNumber(String gstNumber) { this.gstNumber = gstNumber; }

    public String getRegistrationNumber() { return registrationNumber; }
    public void setRegistrationNumber(String registrationNumber) { this.registrationNumber = registrationNumber; }

    public String getLogoUrl() { return logoUrl; }
    public void setLogoUrl(String logoUrl) { this.logoUrl = logoUrl; }

    public String getWebsite() { return website; }
    public void setWebsite(String website) { this.website = website; }

    public OrgStatus getStatus() { return status; }
    public void setStatus(OrgStatus status) { this.status = status; }

    public static OrganizationBuilder builder() { return new OrganizationBuilder(); }

    public static class OrganizationBuilder {
        private Organization org = new Organization();
        public OrganizationBuilder name(String name) { org.setName(name); return this; }
        public OrganizationBuilder email(String email) { org.setEmail(email); return this; }
        public OrganizationBuilder phone(String phone) { org.setPhone(phone); return this; }
        public OrganizationBuilder organizationType(String type) { org.setOrganizationType(type); return this; }
        public OrganizationBuilder industry(String industry) { org.setIndustry(industry); return this; }
        public OrganizationBuilder country(String country) { org.setCountry(country); return this; }
        public OrganizationBuilder state(String state) { org.setState(state); return this; }
        public OrganizationBuilder city(String city) { org.setCity(city); return this; }
        public OrganizationBuilder address(String address) { org.setAddress(address); return this; }
        public OrganizationBuilder postalCode(String code) { org.setPostalCode(code); return this; }
        public OrganizationBuilder gstNumber(String gst) { org.setGstNumber(gst); return this; }
        public OrganizationBuilder registrationNumber(String reg) { org.setRegistrationNumber(reg); return this; }
        public OrganizationBuilder logoUrl(String logo) { org.setLogoUrl(logo); return this; }
        public OrganizationBuilder website(String web) { org.setWebsite(web); return this; }
        public OrganizationBuilder status(OrgStatus status) { org.setStatus(status); return this; }

        public Organization build() { return org; }
    }
}
