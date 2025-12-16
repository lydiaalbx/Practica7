package com.uma.example.springuma.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

import com.uma.example.springuma.model.Medico;
import com.uma.example.springuma.model.service.MedicoService;

@Controller
public class MedicoViewController {

    @Autowired
    private MedicoService medicoService;


    @GetMapping("/medico")
    public String indexMedicoView() {
        return "indexMedico"; 
    }


    @GetMapping("/addMedico")
    public String addMedicoView(Model model) {
        model.addAttribute("medico", new Medico());
        return "addMedico";
    }


    @GetMapping("/listaMedico")
    public String listMedicoView(Model model) {
        model.addAttribute("medicos", medicoService.getAllMedicos());
        return "listaMedico";
    }

 
    @GetMapping("/editMedico/{id}")
    public String editMedicoView(@PathVariable("id") int id, Model model) {
        model.addAttribute("medico", medicoService.getMedico(id));
        return "updateMedico";
}
}
