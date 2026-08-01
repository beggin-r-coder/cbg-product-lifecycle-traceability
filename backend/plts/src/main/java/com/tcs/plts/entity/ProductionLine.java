package com.tcs.plts.entity;

import jakarta.persistence.*;

@Entity
@Table(name = "production_lines")
public class ProductionLine extends BaseEntity {

    @Column(nullable = false)
    private String name;

    @Column(nullable = false, unique = true)
    private String lineCode;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "factory_id")
    private Factory factory;

    private String capacity;
    private String status; // ACTIVE, MAINTENANCE, INACTIVE
    private String shift;  // MORNING, EVENING, NIGHT

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "organization_id")
    private Organization organization;

    public ProductionLine() {}

    public String getName() { return name; }
    public void setName(String name) { this.name = name; }

    public String getLineCode() { return lineCode; }
    public void setLineCode(String lineCode) { this.lineCode = lineCode; }

    public Factory getFactory() { return factory; }
    public void setFactory(Factory factory) { this.factory = factory; }

    public String getCapacity() { return capacity; }
    public void setCapacity(String capacity) { this.capacity = capacity; }

    public String getStatus() { return status; }
    public void setStatus(String status) { this.status = status; }

    public String getShift() { return shift; }
    public void setShift(String shift) { this.shift = shift; }

    public Organization getOrganization() { return organization; }
    public void setOrganization(Organization organization) { this.organization = organization; }

    public static Builder builder() { return new Builder(); }

    public static class Builder {
        private ProductionLine line = new ProductionLine();
        public Builder name(String name) { line.setName(name); return this; }
        public Builder lineCode(String code) { line.setLineCode(code); return this; }
        public Builder factory(Factory f) { line.setFactory(f); return this; }
        public Builder capacity(String cap) { line.setCapacity(cap); return this; }
        public Builder status(String st) { line.setStatus(st); return this; }
        public Builder shift(String shift) { line.setShift(shift); return this; }
        public Builder organization(Organization org) { line.setOrganization(org); return this; }
        public ProductionLine build() { return line; }
    }
}
