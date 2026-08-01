package com.tcs.plts.entity;

import jakarta.persistence.*;

@Entity
@Table(name = "products")
public class Product extends BaseEntity {

    @Column(nullable = false)
    private String name;

    @Column(nullable = false, unique = true)
    private String sku;

    private String category;
    private String description;
    private Double unitPrice;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "organization_id")
    private Organization organization;

    public Product() {}

    public String getName() { return name; }
    public void setName(String name) { this.name = name; }

    public String getSku() { return sku; }
    public void setSku(String sku) { this.sku = sku; }

    public String getCategory() { return category; }
    public void setCategory(String category) { this.category = category; }

    public String getDescription() { return description; }
    public void setDescription(String description) { this.description = description; }

    public Double getUnitPrice() { return unitPrice; }
    public void setUnitPrice(Double unitPrice) { this.unitPrice = unitPrice; }

    public Organization getOrganization() { return organization; }
    public void setOrganization(Organization organization) { this.organization = organization; }

    public static ProductBuilder builder() { return new ProductBuilder(); }

    public static class ProductBuilder {
        private Product p = new Product();
        public ProductBuilder name(String name) { p.setName(name); return this; }
        public ProductBuilder sku(String sku) { p.setSku(sku); return this; }
        public ProductBuilder category(String category) { p.setCategory(category); return this; }
        public ProductBuilder description(String desc) { p.setDescription(desc); return this; }
        public ProductBuilder unitPrice(Double price) { p.setUnitPrice(price); return this; }
        public ProductBuilder organization(Organization org) { p.setOrganization(org); return this; }
        public Product build() { return p; }
    }
}
