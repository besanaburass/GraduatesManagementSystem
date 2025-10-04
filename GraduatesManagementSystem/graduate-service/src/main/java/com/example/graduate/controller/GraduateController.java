package com.example.graduate.controller;

import java.util.List;
import org.springframework.web.bind.annotation.*;
import lombok.RequiredArgsConstructor;
import com.example.graduate.service.GraduateService;
import com.example.graduate.entity.Graduate;

@RestController
@RequestMapping("/api/graduates/")
@RequiredArgsConstructor
public class GraduateController {
    private final GraduateService service;

    @GetMapping
    public List<Graduate> all() { return service.findAll(); }

    @PostMapping
    public Graduate create(@RequestBody Graduate payload) {
        return service.save(payload);
    }

    @GetMapping("{id}")
    public Graduate one(@PathVariable Long id) { return service.findById(id); }
}
