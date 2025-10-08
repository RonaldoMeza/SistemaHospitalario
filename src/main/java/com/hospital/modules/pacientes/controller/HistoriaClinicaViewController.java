package com.hospital.modules.pacientes.controller;

import com.hospital.modules.pacientes.service.HistoriaClinicaService;
import com.hospital.modules.pacientes.service.AntecedenteMedicoService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;


@Controller
@RequestMapping("/historias-clinicas")
@RequiredArgsConstructor
public class HistoriaClinicaViewController {
    
    private final HistoriaClinicaService historiaClinicaService;
    private final AntecedenteMedicoService antecedenteMedicoService;
    
    @GetMapping
    public String listHistorias(Model model) {
        model.addAttribute("pageTitle", "Historias Clínicas");
        model.addAttribute("historias", historiaClinicaService.findAll());
        return "historias-clinicas/list";
    }
    
    @GetMapping("/paciente/{idPaciente}")
    public String viewHistoriaByPaciente(@PathVariable Integer idPaciente, Model model) {
        var historiaOpt = historiaClinicaService.findByPacienteId(idPaciente);
        
        if (historiaOpt.isPresent()) {
            var historia = historiaOpt.get();
            var antecedentes = antecedenteMedicoService.findByHistoriaClinicaId(historia.getIdHistoria());
            
            model.addAttribute("pageTitle", "Historia Clínica");
            model.addAttribute("historia", historia);
            model.addAttribute("antecedentes", antecedentes);
            return "historias-clinicas/detail";
        } else {
            model.addAttribute("error", "No se encontró historia clínica para este paciente");
            return "redirect:/pacientes/ver/" + idPaciente;
        }
    }
    
    @GetMapping("/{id}")
    public String viewHistoria(@PathVariable Integer id, Model model) {
        try {
            var historia = historiaClinicaService.findById(id);
            var antecedentes = antecedenteMedicoService.findByHistoriaClinicaId(id);
            
            model.addAttribute("pageTitle", "Historia Clínica");
            model.addAttribute("historia", historia);
            model.addAttribute("antecedentes", antecedentes);
            return "historias-clinicas/detail";
        } catch (Exception e) {
            model.addAttribute("error", "Historia clínica no encontrada");
            return "redirect:/historias-clinicas";
        }
    }
}