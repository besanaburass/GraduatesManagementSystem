package com.example.network.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.example.network.entity.Connection;

public interface ConnectionRepository extends JpaRepository<Connection, Long> {
}
