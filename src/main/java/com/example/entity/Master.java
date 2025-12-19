package com.example.entity;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.Id;
import lombok.Data;

@Entity
@Data
public class Master
{
    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public void setName(String name) {
        this.name = name;
    }

    public void setExperience(Integer experience) {
        this.experience = experience;
    }

    @Id
    @GeneratedValue
    private Long id;

    public String getName() {
        return name;
    }

    public Integer getExperience() {
        return experience;
    }

    private String name;

    /// Опыт в годах
    private Integer experience;




}
