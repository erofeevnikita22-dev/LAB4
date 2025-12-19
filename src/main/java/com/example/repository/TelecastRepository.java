package com.example.repository;

import com.example.entity.Telecast;
import org.springframework.data.jpa.repository.JpaRepository;

public interface TelecastRepository extends JpaRepository<Telecast, Long>
{
}
