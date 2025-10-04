package com.example.graduate.service;

import java.util.List;
import org.springframework.stereotype.Service;
import lombok.RequiredArgsConstructor;
import com.example.graduate.repository.GraduateRepository;
import com.example.graduate.entity.Graduate;

@Service
@RequiredArgsConstructor
public class GraduateService {
    private final GraduateRepository repo;

    public List<Graduate> findAll() { return repo.findAll(); }
    public Graduate save(Graduate g) { return repo.save(g); }
    public Graduate findById(Long id) { return repo.findById(id).orElse(null); }
}
