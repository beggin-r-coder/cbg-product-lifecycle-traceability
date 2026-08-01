package com.tcs.plts.entity;

import jakarta.persistence.*;

@Entity
@Table(name = "warehouses")
public class Warehouse extends BaseEntity {

    @Column(nullable = false)
    private String name;

    @Column(nullable = false, unique = true)
    private String code;

    private String location;
    private Integer capacityUnits;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "organization_id")
    private Organization organization;

    public Warehouse() {}

    public String getName() { return name; }
    public void setName(String name) { this.name = name; }

    public String getCode() { return code; }
    public void setCode(String code) { this.code = code; }

    public String getLocation() { return location; }
    public void setLocation(String location) { this.location = location; }

    public Integer getCapacityUnits() { return capacityUnits; }
    public void setCapacityUnits(Integer capacityUnits) { this.capacityUnits = capacityUnits; }

    public Organization getOrganization() { return organization; }
    public void setOrganization(Organization organization) { this.organization = organization; }

    public static WarehouseBuilder builder() { return new WarehouseBuilder(); }

    public static class WarehouseBuilder {
        private Warehouse w = new Warehouse();
        public WarehouseBuilder name(String name) { w.setName(name); return this; }
        public WarehouseBuilder code(String code) { w.setCode(code); return this; }
        public WarehouseBuilder location(String location) { w.setLocation(location); return this; }
        public WarehouseBuilder capacityUnits(Integer units) { w.setCapacityUnits(units); return this; }
        public WarehouseBuilder organization(Organization org) { w.setOrganization(org); return this; }
        public Warehouse build() { return w; }
    }
}
