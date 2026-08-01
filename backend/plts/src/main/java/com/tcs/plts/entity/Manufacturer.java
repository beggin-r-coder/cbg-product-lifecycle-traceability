package com.tcs.plts.entity;

import jakarta.persistence.*;

@Entity
@Table(name = "manufacturers")
public class Manufacturer extends BaseEntity {

    @Column(nullable = false)
    private String name;

    private String code;
    private String licenseNumber;

    @OneToOne
    @JoinColumn(name = "organization_id")
    private Organization organization;

    private String contactPerson;
    private String contactEmail;
    private String contactPhone;

    public Manufacturer() {}

    public String getName() { return name; }
    public void setName(String name) { this.name = name; }

    public String getCode() { return code; }
    public void setCode(String code) { this.code = code; }

    public String getLicenseNumber() { return licenseNumber; }
    public void setLicenseNumber(String licenseNumber) { this.licenseNumber = licenseNumber; }

    public Organization getOrganization() { return organization; }
    public void setOrganization(Organization organization) { this.organization = organization; }

    public String getContactPerson() { return contactPerson; }
    public void setContactPerson(String contactPerson) { this.contactPerson = contactPerson; }

    public String getContactEmail() { return contactEmail; }
    public void setContactEmail(String contactEmail) { this.contactEmail = contactEmail; }

    public String getContactPhone() { return contactPhone; }
    public void setContactPhone(String contactPhone) { this.contactPhone = contactPhone; }

    public static ManufacturerBuilder builder() { return new ManufacturerBuilder(); }

    public static class ManufacturerBuilder {
        private Manufacturer mfg = new Manufacturer();
        public ManufacturerBuilder name(String name) { mfg.setName(name); return this; }
        public ManufacturerBuilder code(String code) { mfg.setCode(code); return this; }
        public ManufacturerBuilder licenseNumber(String num) { mfg.setLicenseNumber(num); return this; }
        public ManufacturerBuilder organization(Organization org) { mfg.setOrganization(org); return this; }
        public ManufacturerBuilder contactPerson(String person) { mfg.setContactPerson(person); return this; }
        public ManufacturerBuilder contactEmail(String email) { mfg.setContactEmail(email); return this; }
        public ManufacturerBuilder contactPhone(String phone) { mfg.setContactPhone(phone); return this; }
        public Manufacturer build() { return mfg; }
    }
}
