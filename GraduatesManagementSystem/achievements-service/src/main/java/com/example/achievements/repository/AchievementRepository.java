package com.example.achievements.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.example.achievements.entity.Achievement;

public interface AchievementRepository extends JpaRepository<Achievement, Long> {
}
