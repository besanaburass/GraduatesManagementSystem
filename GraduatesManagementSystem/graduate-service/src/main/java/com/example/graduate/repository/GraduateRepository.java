package com.example.graduate.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.example.graduate.entity.Graduate;

public interface GraduateRepository extends JpaRepository<Graduate, Long> {
}
