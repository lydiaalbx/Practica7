package com.uma.example.springuma.model.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.uma.example.springuma.model.Medico;
import com.uma.example.springuma.model.Prescripcion;
import com.uma.example.springuma.model.repository.MedicoRepository;
import com.uma.example.springuma.model.repository.PrescripcionRepository;

@Service
public class PrescripcionService {

    @Autowired
    private PrescripcionRepository prescripcionRepository;

    @Autowired
    private MedicoRepository medicoRepository;

    // Devuelve una lista con las prescripciones 
    public List<Prescripcion> getAllPrescripciones() {
        return prescripcionRepository.findAll();
    }

    
    public Prescripcion getPrescripcion(Integer id) {
        return prescripcionRepository.getReferenceById(id);
    }

    // Método para crear una prescrpción asociada a un médico
    public Prescripcion addPrescripcion(Integer medicoId, Prescripcion p) {
        Medico medico = medicoRepository.getReferenceById(medicoId);
        p.setMedico(medico);
        return prescripcionRepository.saveAndFlush(p);
    }

    //Método para actualizar una prescrpicón
    public void updatePrescripcion(Prescripcion p) {
        Prescripcion prescripcion = prescripcionRepository.getReferenceById(p.getId());
        prescripcion.setNombre(p.getNombre());
        prescripcion.setFechaInicio(p.getFechaInicio());
        prescripcion.setFechaFin(p.getFechaFin());
        prescripcion.setDescripcion(p.getDescripcion());
        prescripcion.setDosis(p.getDosis());
        prescripcionRepository.save(prescripcion);
    }

    
    public void removePrescripcion(Prescripcion p) {
        prescripcionRepository.delete(p);
    }

    public void removePrescripcionID(Integer id) {
        prescripcionRepository.deleteById(id);
    }
}

