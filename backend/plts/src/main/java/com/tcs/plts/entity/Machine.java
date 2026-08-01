package com.tcs.plts.entity;

import jakarta.persistence.*;

@Entity
@Table(name = "machines")
public class Machine extends BaseEntity {

    @Column(nullable = false)
    private String name;

    @Column(nullable = false, unique = true)
    private String serialNumber;

    private String modelNumber;
    private String machineType;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "factory_id")
    private Factory factory;

    private String status;

    public Machine() {}

    public String getName() { return name; }
    public void setName(String name) { this.name = name; }

    public String getSerialNumber() { return serialNumber; }
    public void setSerialNumber(String serialNumber) { this.serialNumber = serialNumber; }

    public String getModelNumber() { return modelNumber; }
    public void setModelNumber(String modelNumber) { this.modelNumber = modelNumber; }

    public String getMachineType() { return machineType; }
    public void setMachineType(String machineType) { this.machineType = machineType; }

    public Factory getFactory() { return factory; }
    public void setFactory(Factory factory) { this.factory = factory; }

    public String getStatus() { return status; }
    public void setStatus(String status) { this.status = status; }

    public static MachineBuilder builder() { return new MachineBuilder(); }

    public static class MachineBuilder {
        private Machine m = new Machine();
        public MachineBuilder name(String name) { m.setName(name); return this; }
        public MachineBuilder serialNumber(String sn) { m.setSerialNumber(sn); return this; }
        public MachineBuilder modelNumber(String mn) { m.setModelNumber(mn); return this; }
        public MachineBuilder machineType(String mt) { m.setMachineType(mt); return this; }
        public MachineBuilder factory(Factory factory) { m.setFactory(factory); return this; }
        public MachineBuilder status(String status) { m.setStatus(status); return this; }
        public Machine build() { return m; }
    }
}
