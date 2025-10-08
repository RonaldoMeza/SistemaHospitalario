package com.hospital.modules.pacientes.controller;

import com.hospital.modules.pacientes.model.dto.request.HistoriaClinicaRequest;
import com.hospital.modules.pacientes.model.dto.response.HistoriaClinicaResponse;
import com.hospital.modules.pacientes.service.HistoriaClinicaService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/api/historias-clinicas")
@RequiredArgsConstructor
public class HistoriaClinicaController {
    
    private final HistoriaClinicaService historiaClinicaService;
    
    @GetMapping
    public ResponseEntity<List<HistoriaClinicaResponse>> getAll() {
        return ResponseEntity.ok(historiaClinicaService.findAll());
    }
    
    @GetMapping("/{id}")
    public ResponseEntity<HistoriaClinicaResponse> getById(@PathVariable Integer id) {
        return ResponseEntity.ok(historiaClinicaService.findById(id));
    }
    
    @GetMapping("/paciente/{idPaciente}")
    public ResponseEntity<HistoriaClinicaResponse> getByPacienteId(@PathVariable Integer idPaciente) {
        Optional<HistoriaClinicaResponse> historia = historiaClinicaService.findByPacienteId(idPaciente);
        return historia.map(ResponseEntity::ok)
                      .orElse(ResponseEntity.notFound().build());
    }
    
    @PostMapping
    public ResponseEntity<HistoriaClinicaResponse> create(@Valid @RequestBody HistoriaClinicaRequest request) {
        return ResponseEntity.ok(historiaClinicaService.create(request));
    }
    
    @PutMapping("/{id}")
    public ResponseEntity<HistoriaClinicaResponse> update(@PathVariable Integer id, @Valid @RequestBody HistoriaClinicaRequest request) {
        return ResponseEntity.ok(historiaClinicaService.update(id, request));
    }
    
    @PatchMapping("/{id}/archivar")
    public ResponseEntity<Void> archivar(@PathVariable Integer id) {
        historiaClinicaService.archivarHistoria(id);
        return ResponseEntity.noContent().build();
    }
    
    @PatchMapping("/{id}/activar")
    public ResponseEntity<Void> activar(@PathVariable Integer id) {
        historiaClinicaService.activarHistoria(id);
        return ResponseEntity.noContent().build();
    }
}