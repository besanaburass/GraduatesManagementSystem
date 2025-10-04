package com.example.network.service;

import java.util.List;
import org.springframework.stereotype.Service;
import lombok.RequiredArgsConstructor;
import com.example.network.repository.ConnectionRepository;
import com.example.network.entity.Connection;

@Service
@RequiredArgsConstructor
public class ConnectionService {
    private final ConnectionRepository repo;

    public List<Connection> findAll() { return repo.findAll(); }
    public Connection save(Connection g) { return repo.save(g); }
    public Connection findById(Long id) { return repo.findById(id).orElse(null); }
}
