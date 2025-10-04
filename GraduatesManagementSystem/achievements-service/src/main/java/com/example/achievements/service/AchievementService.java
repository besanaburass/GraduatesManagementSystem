package com.example.achievements.service;

import java.util.List;
import org.springframework.stereotype.Service;
import lombok.RequiredArgsConstructor;
import com.example.achievements.repository.AchievementRepository;
import com.example.achievements.entity.Achievement;

@Service
@RequiredArgsConstructor
public class AchievementService {
    private final AchievementRepository repo;

    public List<Achievement> findAll() { return repo.findAll(); }
    public Achievement save(Achievement g) { return repo.save(g); }
    public Achievement findById(Long id) { return repo.findById(id).orElse(null); }
}
