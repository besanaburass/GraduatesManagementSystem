package com.example.career.service;

import java.util.List;
import org.springframework.stereotype.Service;
import lombok.RequiredArgsConstructor;
import com.example.career.repository.CareerRecordRepository;
import com.example.career.entity.CareerRecord;

@Service
@RequiredArgsConstructor
public class CareerRecordService {
    private final CareerRecordRepository repo;

    public List<CareerRecord> findAll() { return repo.findAll(); }
    public CareerRecord save(CareerRecord g) { return repo.save(g); }
    public CareerRecord findById(Long id) { return repo.findById(id).orElse(null); }
}
