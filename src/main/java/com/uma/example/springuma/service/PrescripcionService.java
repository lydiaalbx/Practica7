package com.uma.example.springuma.service;

import java.util.List;
import java.util.Optional;

import org.springframework.stereotype.Service;

import com.uma.example.springuma.model.Medico;
import com.uma.example.springuma.model.Prescripcion;
import com.uma.example.springuma.repository.MedicoRepository;
import com.uma.example.springuma.repository.PrescripcionRepository;

@Service
public class PrescripcionService {

    private final PrescripcionRepository prescripcionRepository;
    private final MedicoRepository medicoRepository;

    public PrescripcionService(PrescripcionRepository prescripcionRepository,
                               MedicoRepository medicoRepository) {
        this.prescripcionRepository = prescripcionRepository;
        this.medicoRepository = medicoRepository;
    }

    // *** Requisito: creación de prescripción por parte del médico ***
    public Prescripcion crearPrescripcion(Long medicoId, Prescripcion datos) {
        Medico medico = medicoRepository.findById(medicoId)
                .orElseThrow(() -> new RuntimeException("Medico no encontrado"));

        datos.setMedico(medico);        // asociamos el médico
        return prescripcionRepository.save(datos);
    }

    // CRUD básico
    public List<Prescripcion> findAll() {
        return prescripcionRepository.findAll();
    }

    public Optional<Prescripcion> findById(Long id) {
        return prescripcionRepository.findById(id);
    }

    public Prescripcion save(Prescripcion p) {
        return prescripcionRepository.save(p);
    }

    public void delete(Long id) {
        prescripcionRepository.deleteById(id);
    }

    public List<Prescripcion> findByMedico(Long medicoId) {
        return prescripcionRepository.findByMedico_Id(medicoId);
    }
}
