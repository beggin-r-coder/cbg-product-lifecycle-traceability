package com.tcs.plts.entity;

import jakarta.persistence.*;
import java.time.LocalDateTime;

@Entity
@Table(name = "production_orders")
public class ProductionOrder extends BaseEntity {

    @Column(nullable = false, unique = true)
    private String orderNumber;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "product_id")
    private Product product;

    private Integer targetQuantity;
    private Integer completedQuantity;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "factory_id")
    private Factory factory;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "production_line_id")
    private ProductionLine productionLine;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "machine_id")
    private Machine machine;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "operator_id")
    private Operator operator;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "organization_id")
    private Organization organization;

    private String rawMaterialsAllocated;

    @Enumerated(EnumType.STRING)
    private OrderStatus status = OrderStatus.CREATED;

    private LocalDateTime startedAt;
    private LocalDateTime completedAt;

    public enum OrderStatus {
        CREATED, SCHEDULED, MATERIALS_ALLOCATED, PRODUCTION_STARTED, PRODUCTION_COMPLETED, READY_FOR_QA, QA_PASSED, READY_FOR_DISPATCH, DISPATCHED, PLANNED, IN_PROGRESS, PAUSED, COMPLETED
    }

    public ProductionOrder() {}

    public String getOrderNumber() { return orderNumber; }
    public void setOrderNumber(String orderNumber) { this.orderNumber = orderNumber; }

    public Product getProduct() { return product; }
    public void setProduct(Product product) { this.product = product; }

    public Integer getTargetQuantity() { return targetQuantity; }
    public void setTargetQuantity(Integer targetQuantity) { this.targetQuantity = targetQuantity; }

    public Integer getCompletedQuantity() { return completedQuantity; }
    public void setCompletedQuantity(Integer completedQuantity) { this.completedQuantity = completedQuantity; }

    public Factory getFactory() { return factory; }
    public void setFactory(Factory factory) { this.factory = factory; }

    public ProductionLine getProductionLine() { return productionLine; }
    public void setProductionLine(ProductionLine productionLine) { this.productionLine = productionLine; }

    public Machine getMachine() { return machine; }
    public void setMachine(Machine machine) { this.machine = machine; }

    public Operator getOperator() { return operator; }
    public void setOperator(Operator operator) { this.operator = operator; }

    public Organization getOrganization() { return organization; }
    public void setOrganization(Organization organization) { this.organization = organization; }

    public String getRawMaterialsAllocated() { return rawMaterialsAllocated; }
    public void setRawMaterialsAllocated(String rawMaterialsAllocated) { this.rawMaterialsAllocated = rawMaterialsAllocated; }

    public OrderStatus getStatus() { return status; }
    public void setStatus(OrderStatus status) { this.status = status; }

    public LocalDateTime getStartedAt() { return startedAt; }
    public void setStartedAt(LocalDateTime startedAt) { this.startedAt = startedAt; }

    public LocalDateTime getCompletedAt() { return completedAt; }
    public void setCompletedAt(LocalDateTime completedAt) { this.completedAt = completedAt; }

    public static ProductionOrderBuilder builder() { return new ProductionOrderBuilder(); }

    public static class ProductionOrderBuilder {
        private ProductionOrder order = new ProductionOrder();
        public ProductionOrderBuilder orderNumber(String num) { order.setOrderNumber(num); return this; }
        public ProductionOrderBuilder product(Product product) { order.setProduct(product); return this; }
        public ProductionOrderBuilder targetQuantity(Integer qty) { order.setTargetQuantity(qty); return this; }
        public ProductionOrderBuilder completedQuantity(Integer qty) { order.setCompletedQuantity(qty); return this; }
        public ProductionOrderBuilder factory(Factory factory) { order.setFactory(factory); return this; }
        public ProductionOrderBuilder productionLine(ProductionLine line) { order.setProductionLine(line); return this; }
        public ProductionOrderBuilder machine(Machine machine) { order.setMachine(machine); return this; }
        public ProductionOrderBuilder operator(Operator operator) { order.setOperator(operator); return this; }
        public ProductionOrderBuilder organization(Organization org) { order.setOrganization(org); return this; }
        public ProductionOrderBuilder rawMaterialsAllocated(String raw) { order.setRawMaterialsAllocated(raw); return this; }
        public ProductionOrderBuilder status(OrderStatus status) { order.setStatus(status); return this; }
        public ProductionOrderBuilder startedAt(LocalDateTime dt) { order.setStartedAt(dt); return this; }
        public ProductionOrderBuilder completedAt(LocalDateTime dt) { order.setCompletedAt(dt); return this; }
        public ProductionOrder build() { return order; }
    }
}
