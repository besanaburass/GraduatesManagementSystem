package com.example.achievements.controller;

import java.util.List;
import org.springframework.web.bind.annotation.*;
import lombok.RequiredArgsConstructor;
import com.example.achievements.service.AchievementService;
import com.example.achievements.entity.Achievement;

@RestController
@RequestMapping("/api/achievements/")
@RequiredArgsConstructor
public class AchievementController {
    private final AchievementService service;

    @GetMapping
    public List<Achievement> all() { return service.findAll(); }

    @PostMapping
    public Achievement create(@RequestBody Achievement payload) {
        return service.save(payload);
    }

    @GetMapping("{id}")
    public Achievement one(@PathVariable Long id) { return service.findById(id); }
}
