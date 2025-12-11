package com.uma.example.springuma.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.uma.example.springuma.model.Prescripcion;

public interface PrescripcionRepository extends JpaRepository<Prescripcion, Long> {
    List<Prescripcion> findByMedico_Id(Long medicoId);
}