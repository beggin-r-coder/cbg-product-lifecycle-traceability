package com.tcs.plts.dto;

public class MachineDto {
    private Long id;
    private String name;
    private String serialNumber;
    private String modelNumber;
    private String machineType;
    private Long factoryId;
    private String status;

    public MachineDto() {}

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public String getName() { return name; }
    public void setName(String name) { this.name = name; }

    public String getSerialNumber() { return serialNumber; }
    public void setSerialNumber(String serialNumber) { this.serialNumber = serialNumber; }

    public String getModelNumber() { return modelNumber; }
    public void setModelNumber(String modelNumber) { this.modelNumber = modelNumber; }

    public String getMachineType() { return machineType; }
    public void setMachineType(String machineType) { this.machineType = machineType; }

    public Long getFactoryId() { return factoryId; }
    public void setFactoryId(Long factoryId) { this.factoryId = factoryId; }

    public String getStatus() { return status; }
    public void setStatus(String status) { this.status = status; }

    public static MachineDtoBuilder builder() { return new MachineDtoBuilder(); }

    public static class MachineDtoBuilder {
        private MachineDto dto = new MachineDto();
        public MachineDtoBuilder id(Long id) { dto.setId(id); return this; }
        public MachineDtoBuilder name(String name) { dto.setName(name); return this; }
        public MachineDtoBuilder serialNumber(String serialNumber) { dto.setSerialNumber(serialNumber); return this; }
        public MachineDtoBuilder modelNumber(String modelNumber) { dto.setModelNumber(modelNumber); return this; }
        public MachineDtoBuilder machineType(String machineType) { dto.setMachineType(machineType); return this; }
        public MachineDtoBuilder factoryId(Long factoryId) { dto.setFactoryId(factoryId); return this; }
        public MachineDtoBuilder status(String status) { dto.setStatus(status); return this; }
        public MachineDto build() { return dto; }
    }
}
