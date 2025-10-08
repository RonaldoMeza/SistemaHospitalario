// PacienteController.java - ACTUALIZADO
package com.hospital.modules.pacientes.controller;

import com.hospital.modules.pacientes.model.dto.request.PacienteRequest;
import com.hospital.modules.pacientes.model.dto.response.PacienteResponse;
import com.hospital.modules.pacientes.service.PacienteService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/pacientes")
@RequiredArgsConstructor
public class PacienteController {
    
    private final PacienteService pacienteService;
    
    @GetMapping
    public ResponseEntity<List<PacienteResponse>> getAll() {
        return ResponseEntity.ok(pacienteService.findAll());
    }
    
    @GetMapping("/activos")
    public ResponseEntity<List<PacienteResponse>> getAllActivos() {
        return ResponseEntity.ok(pacienteService.findAllActivos());
    }
    
    @GetMapping("/{id}")
    public ResponseEntity<PacienteResponse> getById(@PathVariable Integer id) {
        return ResponseEntity.ok(pacienteService.findById(id));
    }
    
    @GetMapping("/dni/{dni}")
    public ResponseEntity<PacienteResponse> getByDni(@PathVariable String dni) {
        return ResponseEntity.ok(pacienteService.findByDni(dni));
    }
    
    @GetMapping("/search")
    public ResponseEntity<List<PacienteResponse>> searchByNombre(@RequestParam String nombre) {
        return ResponseEntity.ok(pacienteService.searchByNombre(nombre));
    }
    
    @PostMapping
    public ResponseEntity<PacienteResponse> create(@Valid @RequestBody PacienteRequest request) {
        return ResponseEntity.ok(pacienteService.create(request));
    }
    
    @PutMapping("/{id}")
    public ResponseEntity<PacienteResponse> update(@PathVariable Integer id, @Valid @RequestBody PacienteRequest request) {
        return ResponseEntity.ok(pacienteService.update(id, request));
    }
    
    // RF1: Desactivar paciente
    @PatchMapping("/{id}/desactivar")
    public ResponseEntity<Void> desactivar(@PathVariable Integer id) {
        pacienteService.desactivarPaciente(id);
        return ResponseEntity.noContent().build();
    }
    
    // RF1: Activar paciente
    @PatchMapping("/{id}/activar")
    public ResponseEntity<Void> activar(@PathVariable Integer id) {
        pacienteService.activarPaciente(id);
        return ResponseEntity.noContent().build();
    }
}