package com.tcs.plts.entity;

import jakarta.persistence.*;

@Entity
@Table(name = "shipments")
public class Shipment extends BaseEntity {

    @Column(nullable = false, unique = true)
    private String trackingNumber;

    private String carrier;
    private String origin;
    private String destination;
    private String status;

    public Shipment() {}

    public String getTrackingNumber() { return trackingNumber; }
    public void setTrackingNumber(String trackingNumber) { this.trackingNumber = trackingNumber; }

    public String getCarrier() { return carrier; }
    public void setCarrier(String carrier) { this.carrier = carrier; }

    public String getOrigin() { return origin; }
    public void setOrigin(String origin) { this.origin = origin; }

    public String getDestination() { return destination; }
    public void setDestination(String destination) { this.destination = destination; }

    public String getStatus() { return status; }
    public void setStatus(String status) { this.status = status; }

    public static ShipmentBuilder builder() { return new ShipmentBuilder(); }

    public static class ShipmentBuilder {
        private Shipment s = new Shipment();
        public ShipmentBuilder trackingNumber(String num) { s.setTrackingNumber(num); return this; }
        public ShipmentBuilder carrier(String carrier) { s.setCarrier(carrier); return this; }
        public ShipmentBuilder origin(String origin) { s.setOrigin(origin); return this; }
        public ShipmentBuilder destination(String destination) { s.setDestination(destination); return this; }
        public ShipmentBuilder status(String status) { s.setStatus(status); return this; }
        public Shipment build() { return s; }
    }
}
