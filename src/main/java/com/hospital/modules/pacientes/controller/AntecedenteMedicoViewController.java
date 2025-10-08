package com.hospital.modules.pacientes.controller;

import com.hospital.modules.pacientes.model.dto.request.AntecedenteMedicoRequest;
import com.hospital.modules.pacientes.service.AntecedenteMedicoService;
import com.hospital.modules.pacientes.service.HistoriaClinicaService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

@Controller
@RequestMapping("/antecedentes-medicos")
@RequiredArgsConstructor
public class AntecedenteMedicoViewController {
    private final AntecedenteMedicoService antecedenteMedicoService;
    private final HistoriaClinicaService historiaClinicaService;

        // Mostrar lista de antecedentes médicos por historia clínica
        @GetMapping("/historia/{idHistoria}")
        public String listByHistoria(@PathVariable Integer idHistoria, Model model) {
            var historia = historiaClinicaService.findById(idHistoria);
            var antecedentes = antecedenteMedicoService.findByHistoriaClinicaId(idHistoria);
            model.addAttribute("pageTitle", "Antecedentes Médicos");
            model.addAttribute("historia", historia);
            model.addAttribute("antecedentes", antecedentes);
            return "historias-clinicas/antecedentes-list";
        }

        // Evitar error 405 en GET /antecedentes-medicos
        @GetMapping
        public String redirectToPacientes() {
            return "redirect:/pacientes";
        }
    // Mostrar formulario para nuevo antecedente
    @GetMapping("/nuevo/{idHistoria}")
    public String showForm(@PathVariable Integer idHistoria, Model model) {
        var historia = historiaClinicaService.findById(idHistoria);
        var request = new AntecedenteMedicoRequest();
        request.setIdHistoria(idHistoria);
        model.addAttribute("pageTitle", "Nuevo Antecedente Médico");
        model.addAttribute("historia", historia);
        model.addAttribute("antecedenteRequest", request);
        return "historias-clinicas/antecedentes-form";
    }

    // Procesar registro de antecedente
    @PostMapping
    public String create(@ModelAttribute AntecedenteMedicoRequest request,
                         RedirectAttributes redirectAttributes) {
        try {
            antecedenteMedicoService.create(request);
            redirectAttributes.addFlashAttribute("success", "Antecedente registrado exitosamente");
        } catch (Exception e) {
            redirectAttributes.addFlashAttribute("error", "Error al registrar antecedente: " + e.getMessage());
        }
        return "redirect:/historias-clinicas/" + request.getIdHistoria();
    }
}
