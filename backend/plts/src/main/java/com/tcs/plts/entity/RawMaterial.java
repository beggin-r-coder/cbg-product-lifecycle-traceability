package com.tcs.plts.entity;

import jakarta.persistence.*;

@Entity
@Table(name = "raw_materials")
public class RawMaterial extends BaseEntity {

    @Column(nullable = false, unique = true)
    private String materialCode;

    @Column(nullable = false)
    private String name;

    private String category;
    private String supplierName;

    private Double totalQuantity;
    private Double reservedQuantity;
    private Double availableQuantity;
    private Double reorderLevel;

    private String unitOfMeasure; // kg, units, meters, liters

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "organization_id")
    private Organization organization;

    public RawMaterial() {}

    public String getMaterialCode() { return materialCode; }
    public void setMaterialCode(String materialCode) { this.materialCode = materialCode; }

    public String getName() { return name; }
    public void setName(String name) { this.name = name; }

    public String getCategory() { return category; }
    public void setCategory(String category) { this.category = category; }

    public String getSupplierName() { return supplierName; }
    public void setSupplierName(String supplierName) { this.supplierName = supplierName; }

    public Double getTotalQuantity() { return totalQuantity; }
    public void setTotalQuantity(Double totalQuantity) { this.totalQuantity = totalQuantity; }

    public Double getReservedQuantity() { return reservedQuantity; }
    public void setReservedQuantity(Double reservedQuantity) { this.reservedQuantity = reservedQuantity; }

    public Double getAvailableQuantity() { return availableQuantity; }
    public void setAvailableQuantity(Double availableQuantity) { this.availableQuantity = availableQuantity; }

    public Double getReorderLevel() { return reorderLevel; }
    public void setReorderLevel(Double reorderLevel) { this.reorderLevel = reorderLevel; }

    public String getUnitOfMeasure() { return unitOfMeasure; }
    public void setUnitOfMeasure(String unitOfMeasure) { this.unitOfMeasure = unitOfMeasure; }

    public Organization getOrganization() { return organization; }
    public void setOrganization(Organization organization) { this.organization = organization; }

    public static Builder builder() { return new Builder(); }

    public static class Builder {
        private RawMaterial rm = new RawMaterial();
        public Builder materialCode(String code) { rm.setMaterialCode(code); return this; }
        public Builder name(String name) { rm.setName(name); return this; }
        public Builder category(String cat) { rm.setCategory(cat); return this; }
        public Builder supplierName(String sup) { rm.setSupplierName(sup); return this; }
        public Builder totalQuantity(Double total) { rm.setTotalQuantity(total); return this; }
        public Builder reservedQuantity(Double res) { rm.setReservedQuantity(res); return this; }
        public Builder availableQuantity(Double avail) { rm.setAvailableQuantity(avail); return this; }
        public Builder reorderLevel(Double level) { rm.setReorderLevel(level); return this; }
        public Builder unitOfMeasure(String uom) { rm.setUnitOfMeasure(uom); return this; }
        public Builder organization(Organization org) { rm.setOrganization(org); return this; }
        public RawMaterial build() { return rm; }
    }
}
