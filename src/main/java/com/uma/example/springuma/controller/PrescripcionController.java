package com.uma.example.springuma.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RestController;

import com.uma.example.springuma.model.Prescripcion;
import com.uma.example.springuma.model.service.PrescripcionService;

import jakarta.servlet.http.HttpServletResponse;

@RestController
public class PrescripcionController {

    @Autowired
    private PrescripcionService prescripcionService;


    @PostMapping(value = "/prescripcion/{medicoId}",
                 consumes = "application/x-www-form-urlencoded")
    public ResponseEntity<?> savePrescripcion(
            @PathVariable Integer medicoId,
            @ModelAttribute("prescripcion") Prescripcion prescripcion,
            HttpServletResponse response) {

        try {
            prescripcionService.addPrescripcion(medicoId, prescripcion);
            response.sendRedirect("/listMedico");
            return ResponseEntity.ok().body("Prescripción creada correctamente");
        } catch (Exception er) {
            return ResponseEntity.status(500).body("Error creando la prescripción: " + er.getMessage());
        }
    }


    @PutMapping(value = "/prescripcion",
                consumes = "application/x-www-form-urlencoded")
    public ResponseEntity<?> updatePrescripcion(
            @ModelAttribute("prescripcion") Prescripcion prescripcion,
            HttpServletResponse response) {

        try {
            prescripcionService.updatePrescripcion(prescripcion);
            response.sendRedirect("/listMedico");
            return ResponseEntity.ok().body("Prescripción actualizada correctamente");
        } catch (Exception er) {
            return ResponseEntity.status(500).body("Error actualizando la prescripción: " + er.getMessage());
        }
    }

 
    @DeleteMapping("/prescripcion/{id}")
    public ResponseEntity<?> deletePrescripcion(
            @PathVariable int id,
            HttpServletResponse response) {

        try {
            prescripcionService.removePrescripcionID(id);
            response.sendRedirect("/listPrescripcion");
            return ResponseEntity.ok().body("Prescripción eliminada correctamente");
        } catch (Exception er) {
            return ResponseEntity.status(500).body("Error eliminando la prescripción: " + er.getMessage());
        }
    }
}

