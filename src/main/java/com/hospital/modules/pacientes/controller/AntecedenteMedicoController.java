package com.hospital.modules.pacientes.controller;

import com.hospital.modules.pacientes.model.dto.request.AntecedenteMedicoRequest;
import com.hospital.modules.pacientes.model.dto.response.AntecedenteMedicoResponse;
import com.hospital.modules.pacientes.service.AntecedenteMedicoService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/antecedentes-medicos")
@RequiredArgsConstructor
public class AntecedenteMedicoController {
    
    private final AntecedenteMedicoService antecedenteMedicoService;
    
    // RF3: Consultar antecedentes por paciente
    @GetMapping("/paciente/{idPaciente}")
    public ResponseEntity<List<AntecedenteMedicoResponse>> getByPaciente(@PathVariable Integer idPaciente) {
        return ResponseEntity.ok(antecedenteMedicoService.findByPacienteId(idPaciente));
    }
    
    // RF3: Consultar antecedentes por historia clínica
    @GetMapping("/historia-clinica/{idHistoria}")
    public ResponseEntity<List<AntecedenteMedicoResponse>> getByHistoriaClinica(@PathVariable Integer idHistoria) {
        return ResponseEntity.ok(antecedenteMedicoService.findByHistoriaClinicaId(idHistoria));
    }
    
    // RF3: Registrar antecedente médico
    @PostMapping
    public ResponseEntity<AntecedenteMedicoResponse> create(@Valid @RequestBody AntecedenteMedicoRequest request) {
        return ResponseEntity.ok(antecedenteMedicoService.create(request));
    }
    
    @PutMapping("/{id}")
    public ResponseEntity<AntecedenteMedicoResponse> update(@PathVariable Integer id, @Valid @RequestBody AntecedenteMedicoRequest request) {
        return ResponseEntity.ok(antecedenteMedicoService.update(id, request));
    }
    
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Integer id) {
        antecedenteMedicoService.delete(id);
        return ResponseEntity.noContent().build();
    }
}