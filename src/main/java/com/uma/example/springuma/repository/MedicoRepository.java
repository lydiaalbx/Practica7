package com.uma.example.springuma.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.uma.example.springuma.model.Medico;

public interface MedicoRepository extends JpaRepository<Medico, Long> {
    Medico findByDni(String dni);
}