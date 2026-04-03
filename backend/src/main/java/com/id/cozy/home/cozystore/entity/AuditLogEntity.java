package com.id.cozy.home.cozystore.entity;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.PrePersist;
import jakarta.persistence.SequenceGenerator;
import jakarta.persistence.Table;
import java.time.LocalDateTime;

@Entity
@Table(name = "AUDIT_LOGS")
public class AuditLogEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "audit_log_seq")
    @SequenceGenerator(name = "audit_log_seq", sequenceName = "AUDIT_LOGS_SEQ", allocationSize = 1)
    private Long id;

    @Column(name = "ACTION_TYPE", nullable = false, length = 80)
    private String actionType;

    @Column(nullable = false, length = 120)
    private String actor;

    @Column(name = "ENTITY_NAME", nullable = false, length = 80)
    private String entityName;

    @Column(name = "ENTITY_ID")
    private Long entityId;

    @Column(nullable = false, length = 2000)
    private String details;

    @Column(name = "CREATED_AT", nullable = false)
    private LocalDateTime createdAt;

    protected AuditLogEntity() {
    }

    public AuditLogEntity(String actionType, String actor, String entityName, Long entityId, String details) {
        this.actionType = actionType;
        this.actor = actor;
        this.entityName = entityName;
        this.entityId = entityId;
        this.details = details;
    }

    @PrePersist
    void prePersist() {
        if (createdAt == null) {
            createdAt = LocalDateTime.now();
        }
    }

    public Long getId() {
        return id;
    }

    public String getActionType() {
        return actionType;
    }

    public String getActor() {
        return actor;
    }

    public String getEntityName() {
        return entityName;
    }

    public Long getEntityId() {
        return entityId;
    }

    public String getDetails() {
        return details;
    }

    public LocalDateTime getCreatedAt() {
        return createdAt;
    }
}
