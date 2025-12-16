package com.uma.example.springuma.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

import com.uma.example.springuma.model.Prescripcion;
import com.uma.example.springuma.model.service.PrescripcionService;

@Controller
public class PrescripcionViewController {

    @Autowired
    private PrescripcionService prescripcionService;


    @GetMapping("/indexPrescripcion")
    public String indexPrescripcionView() {
        return "indexPrescripcion";
    }

    @GetMapping("/addPrescripcion")
    public String addPrescripcionView(Model model) {
        model.addAttribute("prescripcion", new Prescripcion());
        return "addPrescripcion";
    }


    @GetMapping("/listPrescripcion")
    public String listPrescripcionView(Model model) {
        model.addAttribute("prescripciones", prescripcionService.getAllPrescripciones());
        return "listPrescripcion";
    }


    @GetMapping("/editPrescripcion/{id}")
    public String editPrescripcionView(@PathVariable("id") Integer id, Model model) {
        model.addAttribute("prescripcion", prescripcionService.getPrescripcion(id));
        return "updatePrescripcion";
}
}