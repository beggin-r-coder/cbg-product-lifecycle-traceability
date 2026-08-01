package com.tcs.plts.entity;

import jakarta.persistence.*;

@Entity
@Table(name = "factories")
public class Factory extends BaseEntity {

    @Column(nullable = false)
    private String name;

    @Column(nullable = false, unique = true)
    private String factoryCode;

    private String location;
    private String city;
    private String country;
    private String capacity;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "organization_id")
    private Organization organization;

    private String status;

    public Factory() {}

    public String getName() { return name; }
    public void setName(String name) { this.name = name; }

    public String getFactoryCode() { return factoryCode; }
    public void setFactoryCode(String factoryCode) { this.factoryCode = factoryCode; }

    public String getLocation() { return location; }
    public void setLocation(String location) { this.location = location; }

    public String getCity() { return city; }
    public void setCity(String city) { this.city = city; }

    public String getCountry() { return country; }
    public void setCountry(String country) { this.country = country; }

    public String getCapacity() { return capacity; }
    public void setCapacity(String capacity) { this.capacity = capacity; }

    public Organization getOrganization() { return organization; }
    public void setOrganization(Organization organization) { this.organization = organization; }

    public String getStatus() { return status; }
    public void setStatus(String status) { this.status = status; }

    public static FactoryBuilder builder() { return new FactoryBuilder(); }

    public static class FactoryBuilder {
        private Factory f = new Factory();
        public FactoryBuilder name(String name) { f.setName(name); return this; }
        public FactoryBuilder factoryCode(String code) { f.setFactoryCode(code); return this; }
        public FactoryBuilder location(String loc) { f.setLocation(loc); return this; }
        public FactoryBuilder city(String city) { f.setCity(city); return this; }
        public FactoryBuilder country(String country) { f.setCountry(country); return this; }
        public FactoryBuilder capacity(String capacity) { f.setCapacity(capacity); return this; }
        public FactoryBuilder organization(Organization org) { f.setOrganization(org); return this; }
        public FactoryBuilder status(String status) { f.setStatus(status); return this; }
        public Factory build() { return f; }
    }
}
