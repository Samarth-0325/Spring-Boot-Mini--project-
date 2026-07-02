package com.example.miniProject.Repository;

import com.example.miniProject.UserEntity.Entity;
import org.springframework.data.jpa.repository.JpaRepository;

// For Sql, extends JpaRepository in your database class...

public interface database extends JpaRepository <Entity, Integer> {
}
