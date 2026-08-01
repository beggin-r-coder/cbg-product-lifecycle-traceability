package com.tcs.plts.entity;

import jakarta.persistence.*;

import java.time.LocalDateTime;

@Entity
@Table(name = "audit_logs")
public class AuditLog extends BaseEntity {

    private String action;
    private String entityName;
    private String entityId;
    private String performedBy;

    @Column(length = 2000)
    private String details;

    private LocalDateTime timestamp;

    public AuditLog() {}

    public String getAction() { return action; }
    public void setAction(String action) { this.action = action; }

    public String getEntityName() { return entityName; }
    public void setEntityName(String entityName) { this.entityName = entityName; }

    public String getEntityId() { return entityId; }
    public void setEntityId(String entityId) { this.entityId = entityId; }

    public String getPerformedBy() { return performedBy; }
    public void setPerformedBy(String performedBy) { this.performedBy = performedBy; }

    public String getDetails() { return details; }
    public void setDetails(String details) { this.details = details; }

    public LocalDateTime getTimestamp() { return timestamp; }
    public void setTimestamp(LocalDateTime timestamp) { this.timestamp = timestamp; }

    public static AuditLogBuilder builder() { return new AuditLogBuilder(); }

    public static class AuditLogBuilder {
        private AuditLog log = new AuditLog();
        public AuditLogBuilder action(String action) { log.setAction(action); return this; }
        public AuditLogBuilder entityName(String name) { log.setEntityName(name); return this; }
        public AuditLogBuilder entityId(String id) { log.setEntityId(id); return this; }
        public AuditLogBuilder performedBy(String by) { log.setPerformedBy(by); return this; }
        public AuditLogBuilder details(String details) { log.setDetails(details); return this; }
        public AuditLogBuilder timestamp(LocalDateTime dt) { log.setTimestamp(dt); return this; }
        public AuditLog build() { return log; }
    }
}
