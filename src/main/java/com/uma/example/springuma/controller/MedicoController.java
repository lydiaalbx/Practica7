package com.uma.example.springuma.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RestController;

import com.uma.example.springuma.model.Medico;
import com.uma.example.springuma.model.service.MedicoService;

import jakarta.servlet.http.HttpServletResponse;

@RestController
public class MedicoController {

    @Autowired
    private MedicoService MedicoService;


    @PostMapping(value="/medico", consumes="application/x-www-form-urlencoded")
    public ResponseEntity<?> saveMedico(@ModelAttribute("medico") Medico medico, HttpServletResponse response) {
        try {
            MedicoService.addMedico(medico);
            response.sendRedirect("/listaMedico");
            return ResponseEntity.ok().body("Médico creado correctamente");
        } catch (Exception er) {
            return ResponseEntity.status(500).body("Error creando el médico: " + er.getMessage());
        }
        
    }

    @PutMapping(value="/medico", consumes="application/x-www-form-urlencoded")
    public ResponseEntity<?> updateMedico(@ModelAttribute("medico") Medico medico, HttpServletResponse response) {
        try {
            MedicoService.updateMedico(medico);
            response.sendRedirect("/listaMedico");
            return ResponseEntity.ok().body("Médico actualizado correctamente");
        } catch (Exception er) {
            return ResponseEntity.status(500).body("Error actualizando el médico: " + er.getMessage());
        }
    }

    @DeleteMapping("/medico/{id}")
    public ResponseEntity<?> deleteMedico(@PathVariable("id") int id, HttpServletResponse response) {
        try {
            MedicoService.removeMedicoID(id);
            response.sendRedirect("/listaMedico");
            return ResponseEntity.ok().body("Médico eliminado correctamente");
        } catch (Exception er) {
            return ResponseEntity.status(500).body("Error eliminando el médico: " + er.getMessage());
 }
}





}
