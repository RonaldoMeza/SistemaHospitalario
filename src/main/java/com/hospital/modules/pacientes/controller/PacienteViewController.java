package com.hospital.modules.pacientes.controller;

import com.hospital.modules.pacientes.model.dto.request.PacienteRequest;
import com.hospital.modules.pacientes.model.dto.response.PacienteResponse;
import com.hospital.modules.pacientes.service.PacienteService;
import lombok.RequiredArgsConstructor;

import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

@Controller
@RequestMapping("/pacientes")
@RequiredArgsConstructor
public class PacienteViewController {

    private final PacienteService pacienteService;

    @GetMapping
    public String listPacientes(@RequestParam(required = false) String q,
                                @RequestParam(required = false) String estado,
                                Model model) {

        List<PacienteResponse> pacientes;

        if (q != null && !q.trim().isEmpty()) {
            pacientes = pacienteService.searchByNombre(q.trim());
        } else {
            pacientes = pacienteService.findAll();
        }

        if (estado != null && !estado.isEmpty()) {
            pacientes = pacientes.stream()
                    .filter(p -> p.getEstado().equalsIgnoreCase(estado))
                    .collect(Collectors.toList());
        }

        model.addAttribute("pageTitle", "Gestión de Pacientes");
        model.addAttribute("pacientes", pacientes);
        model.addAttribute("query", q);
        model.addAttribute("estado", estado);
        model.addAttribute("totalPacientes", pacienteService.findAll().size());
        model.addAttribute("totalActivos", pacienteService.findAllActivos().size());
        model.addAttribute("totalInactivos", pacienteService.findAllInactivos().size());

        return "pacientes/list";
    }

    @GetMapping("/nuevo")
    public String showCreateForm(Model model) {
        model.addAttribute("pageTitle", "Nuevo Paciente");
        model.addAttribute("pacienteRequest", new PacienteRequest());
        return "pacientes/form";
    }

    @GetMapping("/editar/{id}")
    public String showEditForm(@PathVariable Integer id, Model model) {
        var paciente = pacienteService.findById(id);
        var request = new PacienteRequest();
        // Mapear datos del response al request
        request.setDni(paciente.getDni());
        request.setNombres(paciente.getNombres());
        request.setApellidos(paciente.getApellidos());
        request.setFechaNacimiento(paciente.getFechaNacimiento());
        request.setSexo(paciente.getSexo());
        request.setDireccion(paciente.getDireccion());
        request.setTelefono(paciente.getTelefono());
        request.setCorreo(paciente.getCorreo());

        model.addAttribute("pageTitle", "Editar Paciente");
        model.addAttribute("pacienteRequest", request);
        model.addAttribute("pacienteId", id);
        return "pacientes/form";
    }

    @GetMapping("/ver/{id}")
    public String viewPaciente(@PathVariable Integer id, Model model) {
        model.addAttribute("pageTitle", "Detalles del Paciente");
        model.addAttribute("paciente", pacienteService.findById(id));
        return "pacientes/view";
    }

    @PostMapping
    public String createPaciente(@ModelAttribute PacienteRequest request,
            RedirectAttributes redirectAttributes) {
        try {
            pacienteService.create(request);
            redirectAttributes.addFlashAttribute("success", "Paciente creado exitosamente");
        } catch (Exception e) {
            redirectAttributes.addFlashAttribute("error", "Error al crear paciente: " + e.getMessage());
        }
        return "redirect:/pacientes";
    }

    @PostMapping("/editar/{id}")
    public String updatePaciente(@PathVariable Integer id,
            @ModelAttribute PacienteRequest request,
            RedirectAttributes redirectAttributes) {
        try {
            pacienteService.update(id, request);
            redirectAttributes.addFlashAttribute("success", "Paciente actualizado exitosamente");
        } catch (Exception e) {
            redirectAttributes.addFlashAttribute("error", "Error al actualizar paciente: " + e.getMessage());
        }
        return "redirect:/pacientes";
    }

    @PostMapping("/desactivar/{id}")
    public String desactivarPaciente(@PathVariable Integer id,
            RedirectAttributes redirectAttributes) {
        try {
            pacienteService.desactivarPaciente(id);
            redirectAttributes.addFlashAttribute("success", "Paciente desactivado exitosamente");
        } catch (Exception e) {
            redirectAttributes.addFlashAttribute("error", "Error al desactivar paciente: " + e.getMessage());
        }
        return "redirect:/pacientes";
    }

    @PostMapping("/activar/{id}")
    public String activarPaciente(@PathVariable Integer id,
            RedirectAttributes redirectAttributes) {
        try {
            pacienteService.activarPaciente(id);
            redirectAttributes.addFlashAttribute("success", "Paciente activado exitosamente");
        } catch (Exception e) {
            redirectAttributes.addFlashAttribute("error", "Error al activar paciente: " + e.getMessage());
        }
        return "redirect:/pacientes";
    }

    // En PacienteViewController.java - AGREGAR estos métodos
    @GetMapping("/buscar")
    public String searchPacientes(@RequestParam(required = false) String q,
            @RequestParam(required = false) String estado,
            Model model) {

        List<PacienteResponse> resultados = new ArrayList<>();

        if (q != null && !q.trim().isEmpty()) {
            // Búsqueda por nombre/apellido
            resultados = pacienteService.searchByNombre(q.trim());

            // Filtrar por estado si se especifica
            if (estado != null && !estado.isEmpty()) {
                resultados = resultados.stream()
                        .filter(p -> p.getEstado().equals(estado))
                        .collect(Collectors.toList());
            }
        } else if (estado != null && !estado.isEmpty()) {
            // Solo filtrar por estado
            if (estado.equals("ACTIVO")) {
                resultados = pacienteService.findAllActivos();
            } else {
                resultados = pacienteService.findAll().stream()
                        .filter(p -> p.getEstado().equals(estado))
                        .collect(Collectors.toList());
            }
        }

        // Estadísticas para búsquedas rápidas
        var todosPacientes = pacienteService.findAll();
        var activos = pacienteService.findAllActivos();

        model.addAttribute("pageTitle", "Buscar Pacientes");
        model.addAttribute("query", q);
        model.addAttribute("estado", estado);
        model.addAttribute("resultados", resultados);
        model.addAttribute("totalPacientes", todosPacientes.size());
        model.addAttribute("totalActivos", activos.size());
        model.addAttribute("totalInactivos", todosPacientes.size() - activos.size());

        return "pacientes/search";
    }

    @GetMapping("/search")
    public String quickSearch(@RequestParam String nombre, RedirectAttributes redirectAttributes) {
        var resultados = pacienteService.searchByNombre(nombre);
        if (resultados.size() == 1) {
            // Si solo hay un resultado, redirigir directamente
            return "redirect:/pacientes/ver/" + resultados.get(0).getIdPaciente();
        } else {
            redirectAttributes.addAttribute("q", nombre);
            return "redirect:/pacientes/buscar";
        }
    }
}