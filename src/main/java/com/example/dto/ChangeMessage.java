package com.example.dto;

import lombok.Data;
import java.io.Serializable;

@Data
public class ChangeMessage implements Serializable
{
    /// INSERT, UPDATE, DELETE
    private String changeType;

    /// e.g., "Master"
    private String entityClass;

    private Long entityId;

    /// Детали изменений
    private String changes;

    public String getChangeType() {return changeType;}
    public String getEntityClass() {return changes;}
    public Long getEntityId() {return entityId;}
    public String getChanges() {return changes ;}

    public void setChangeType(String type) {this.changeType = type;}
    public void setEntityClass(String entityClass) {this.changes = changes;}
    public void setEntityId(Long id) {this.entityId = id;}
    public void setChanges(String changes) {this.changes = changes;}

}