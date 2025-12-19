package com.example.entity;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.Id;
import lombok.Data;

@Entity
@Data
public class LogEntry
{
    @Id
    @GeneratedValue
    private Long id;

    public String getChangeType() {
        return changeType;
    }

    public Long getId() {
        return id;
    }

    public String getEntityClass() {
        return entityClass;
    }

    public Long getEntityId() {
        return entityId;
    }

    public String getTimestamp() {
        return timestamp;
    }

    public String getChanges() {
        return changes;
    }

    public void setChangeType(String changeType) {
        this.changeType = changeType;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public void setEntityClass(String entityClass) {
        this.entityClass = entityClass;
    }

    public void setEntityId(Long entityId) {
        this.entityId = entityId;
    }

    public void setChanges(String changes) {
        this.changes = changes;
    }

    public void setTimestamp(String timestamp) {
        this.timestamp = timestamp;
    }

    /// INSERT, UPDATE, DELETE
    private String changeType;

    /// e.g., "Master"
    private String entityClass;
    private Long entityId;

    /// Детали
    private String changes;

    /// Время изменения
    private String timestamp;
}
