package com.uma.example.springuma.controller;

import java.util.List;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import com.uma.example.springuma.model.Prescripcion;
import com.uma.example.springuma.service.PrescripcionService;

@RestController
@RequestMapping("/prescripciones")
public class PrescripcionController {

    private final PrescripcionService prescripcionService;

    public PrescripcionController(PrescripcionService prescripcionService) {
        this.prescripcionService = prescripcionService;
    }

    // CRUD genérico
    @GetMapping
    public List<Prescripcion> listar() {
        return prescripcionService.findAll();
    }

    @GetMapping("/{id}")
    public ResponseEntity<Prescripcion> obtener(@PathVariable Long id) {
        return prescripcionService.findById(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @PutMapping("/{id}")
    public ResponseEntity<Prescripcion> actualizar(@PathVariable Long id,
                                                   @RequestBody Prescripcion p) {
        return prescripcionService.findById(id)
                .map(existing -> {
                    p.setId(id);
                    return ResponseEntity.ok(prescripcionService.save(p));
                })
                .orElse(ResponseEntity.notFound().build());
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> borrar(@PathVariable Long id) {
        prescripcionService.delete(id);
        return ResponseEntity.noContent().build();
    }

    // *** Endpoint clave: crear prescripción para un médico concreto ***
    @PostMapping("/medico/{medicoId}")
    public Prescripcion crearParaMedico(@PathVariable Long medicoId,
                                        @RequestBody Prescripcion datos) {
        return prescripcionService.crearPrescripcion(medicoId, datos);
    }

    // Opcional: listar prescripciones de un médico
    @GetMapping("/medico/{medicoId}")
    public List<Prescripcion> listarPorMedico(@PathVariable Long medicoId) {
        return prescripcionService.findByMedico(medicoId);
    }
}
