package com.uma.example.springuma.model.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.uma.example.springuma.model.Medico;
import com.uma.example.springuma.model.repository.MedicoRepository;

@Service
public class MedicoService {

    @Autowired
    private MedicoRepository medicoRepository;


    public List<Medico> getAllMedicos() {
        return medicoRepository.findAll();
    }

    public Medico getMedico(Integer id) {
        return medicoRepository.getReferenceById(id);
    }

    public Medico addMedico(Medico m) {
        return medicoRepository.saveAndFlush(m);
    }

    // Método para actualizar el médico
    public void updateMedico(Medico m) {
        Medico medico = medicoRepository.getReferenceById(m.getId());
        medico.setNombre(m.getNombre());
        medico.setApellidos(m.getApellidos());
        medico.setTelefono(m.getTelefono());
        medico.setContrasenya(m.getContrasenya());
        medico.setNumColegiado(m.getNumColegiado());
        medico.setEspecialidad(m.getEspecialidad());
        medico.setFirmaElectronica(m.getFirmaElectronica());
        medicoRepository.save(medico);
    }

    
    public void removeMedico(Medico m) {
        medicoRepository.delete(m);
    }

    public void removeMedicoID(Integer id) {
        medicoRepository.deleteById(id);
    }

    
}
