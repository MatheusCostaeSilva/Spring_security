package com.example.demo.repository;

import com.example.demo.model.evmModel;
import org.springframework.data.jpa.repository.JpaRepository;

public interface evmRepository extends JpaRepository<evmModel, Long> {
}
