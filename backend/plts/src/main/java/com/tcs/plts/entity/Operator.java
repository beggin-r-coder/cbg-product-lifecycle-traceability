package com.tcs.plts.entity;

import jakarta.persistence.*;

@Entity
@Table(name = "operators")
public class Operator extends BaseEntity {

    @Column(nullable = false)
    private String fullName;

    @Column(nullable = false, unique = true)
    private String employeeId;

    private String skillLevel;
    private String shift;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "factory_id")
    private Factory factory;

    private String status;

    public Operator() {}

    public String getFullName() { return fullName; }
    public void setFullName(String fullName) { this.fullName = fullName; }

    public String getEmployeeId() { return employeeId; }
    public void setEmployeeId(String employeeId) { this.employeeId = employeeId; }

    public String getSkillLevel() { return skillLevel; }
    public void setSkillLevel(String skillLevel) { this.skillLevel = skillLevel; }

    public String getShift() { return shift; }
    public void setShift(String shift) { this.shift = shift; }

    public Factory getFactory() { return factory; }
    public void setFactory(Factory factory) { this.factory = factory; }

    public String getStatus() { return status; }
    public void setStatus(String status) { this.status = status; }

    public static OperatorBuilder builder() { return new OperatorBuilder(); }

    public static class OperatorBuilder {
        private Operator o = new Operator();
        public OperatorBuilder fullName(String name) { o.setFullName(name); return this; }
        public OperatorBuilder employeeId(String id) { o.setEmployeeId(id); return this; }
        public OperatorBuilder skillLevel(String level) { o.setSkillLevel(level); return this; }
        public OperatorBuilder shift(String shift) { o.setShift(shift); return this; }
        public OperatorBuilder factory(Factory factory) { o.setFactory(factory); return this; }
        public OperatorBuilder status(String status) { o.setStatus(status); return this; }
        public Operator build() { return o; }
    }
}
