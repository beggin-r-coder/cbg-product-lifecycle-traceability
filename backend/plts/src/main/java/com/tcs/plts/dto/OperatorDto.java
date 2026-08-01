package com.tcs.plts.dto;

public class OperatorDto {
    private Long id;
    private String fullName;
    private String employeeId;
    private String skillLevel;
    private String shift;
    private Long factoryId;
    private String status;

    public OperatorDto() {}

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public String getFullName() { return fullName; }
    public void setFullName(String fullName) { this.fullName = fullName; }

    public String getEmployeeId() { return employeeId; }
    public void setEmployeeId(String employeeId) { this.employeeId = employeeId; }

    public String getSkillLevel() { return skillLevel; }
    public void setSkillLevel(String skillLevel) { this.skillLevel = skillLevel; }

    public String getShift() { return shift; }
    public void setShift(String shift) { this.shift = shift; }

    public Long getFactoryId() { return factoryId; }
    public void setFactoryId(Long factoryId) { this.factoryId = factoryId; }

    public String getStatus() { return status; }
    public void setStatus(String status) { this.status = status; }

    public static OperatorDtoBuilder builder() { return new OperatorDtoBuilder(); }

    public static class OperatorDtoBuilder {
        private OperatorDto dto = new OperatorDto();
        public OperatorDtoBuilder id(Long id) { dto.setId(id); return this; }
        public OperatorDtoBuilder fullName(String fullName) { dto.setFullName(fullName); return this; }
        public OperatorDtoBuilder employeeId(String employeeId) { dto.setEmployeeId(employeeId); return this; }
        public OperatorDtoBuilder skillLevel(String skillLevel) { dto.setSkillLevel(skillLevel); return this; }
        public OperatorDtoBuilder shift(String shift) { dto.setShift(shift); return this; }
        public OperatorDtoBuilder factoryId(Long factoryId) { dto.setFactoryId(factoryId); return this; }
        public OperatorDtoBuilder status(String status) { dto.setStatus(status); return this; }
        public OperatorDto build() { return dto; }
    }
}
