package com.uma.example.springuma.model.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.uma.example.springuma.model.Prescripcion;

public interface PrescripcionRepository extends JpaRepository<Prescripcion, Integer> {
}