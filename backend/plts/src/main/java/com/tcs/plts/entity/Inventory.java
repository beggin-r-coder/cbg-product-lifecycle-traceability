package com.tcs.plts.entity;

import jakarta.persistence.*;

@Entity
@Table(name = "inventories")
public class Inventory extends BaseEntity {

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "product_id")
    private Product product;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "warehouse_id")
    private Warehouse warehouse;

    private Integer quantityAvailable;
    private Integer quantityReserved;

    public Inventory() {}

    public Product getProduct() { return product; }
    public void setProduct(Product product) { this.product = product; }

    public Warehouse getWarehouse() { return warehouse; }
    public void setWarehouse(Warehouse warehouse) { this.warehouse = warehouse; }

    public Integer getQuantityAvailable() { return quantityAvailable; }
    public void setQuantityAvailable(Integer quantityAvailable) { this.quantityAvailable = quantityAvailable; }

    public Integer getQuantityReserved() { return quantityReserved; }
    public void setQuantityReserved(Integer quantityReserved) { this.quantityReserved = quantityReserved; }

    public static InventoryBuilder builder() { return new InventoryBuilder(); }

    public static class InventoryBuilder {
        private Inventory i = new Inventory();
        public InventoryBuilder product(Product product) { i.setProduct(product); return this; }
        public InventoryBuilder warehouse(Warehouse warehouse) { i.setWarehouse(warehouse); return this; }
        public InventoryBuilder quantityAvailable(Integer qty) { i.setQuantityAvailable(qty); return this; }
        public InventoryBuilder quantityReserved(Integer qty) { i.setQuantityReserved(qty); return this; }
        public Inventory build() { return i; }
    }
}
