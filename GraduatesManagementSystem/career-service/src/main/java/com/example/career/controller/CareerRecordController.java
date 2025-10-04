package com.example.career.controller;

import java.util.List;
import org.springframework.web.bind.annotation.*;
import lombok.RequiredArgsConstructor;
import com.example.career.service.CareerRecordService;
import com.example.career.entity.CareerRecord;

@RestController
@RequestMapping("/api/careers/")
@RequiredArgsConstructor
public class CareerRecordController {
    private final CareerRecordService service;

    @GetMapping
    public List<CareerRecord> all() { return service.findAll(); }

    @PostMapping
    public CareerRecord create(@RequestBody CareerRecord payload) {
        return service.save(payload);
    }

    @GetMapping("{id}")
    public CareerRecord one(@PathVariable Long id) { return service.findById(id); }
}
