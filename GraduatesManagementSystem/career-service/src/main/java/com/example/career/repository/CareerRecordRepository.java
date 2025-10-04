package com.example.career.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.example.career.entity.CareerRecord;

public interface CareerRecordRepository extends JpaRepository<CareerRecord, Long> {
}
