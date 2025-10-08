package com.hospital.modules.pacientes.controller;

import com.hospital.modules.pacientes.service.PacienteService;
import com.hospital.modules.pacientes.service.HistoriaClinicaService;
import com.hospital.modules.pacientes.service.AntecedenteMedicoService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import java.util.HashMap;
import java.util.Map;

@Controller
@RequiredArgsConstructor
public class DashboardController {
    
    private final PacienteService pacienteService;
    private final HistoriaClinicaService historiaClinicaService;
    private final AntecedenteMedicoService antecedenteMedicoService;
    
    @GetMapping("/")
    public String index(Model model) {
        Map<String, Object> estadisticas = new HashMap<>();
        
        try {
            estadisticas.put("pacientesActivos", pacienteService.findAllActivos().size());
            estadisticas.put("totalHistorias", historiaClinicaService.findAll().size());
            estadisticas.put("totalAntecedentes", antecedenteMedicoService.findByPacienteId(1).size()); // Ejemplo
        } catch (Exception e) {
            estadisticas.put("pacientesActivos", 0);
            estadisticas.put("totalHistorias", 0);
            estadisticas.put("totalAntecedentes", 0);
        }
        
        model.addAttribute("pageTitle", "Inicio");
        model.addAttribute("estadisticas", estadisticas);
        return "index";
    }
}