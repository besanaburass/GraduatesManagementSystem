package com.example.network.controller;

import java.util.List;
import org.springframework.web.bind.annotation.*;
import lombok.RequiredArgsConstructor;
import com.example.network.service.ConnectionService;
import com.example.network.entity.Connection;

@RestController
@RequestMapping("/api/network/")
@RequiredArgsConstructor
public class ConnectionController {
    private final ConnectionService service;

    @GetMapping
    public List<Connection> all() { return service.findAll(); }

    @PostMapping
    public Connection create(@RequestBody Connection payload) {
        return service.save(payload);
    }

    @GetMapping("{id}")
    public Connection one(@PathVariable Long id) { return service.findById(id); }
}
