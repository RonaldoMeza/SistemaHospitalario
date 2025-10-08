package com.hospital.modules.pacientes.service;

import com.hospital.modules.pacientes.model.dto.request.HistoriaClinicaRequest;
import com.hospital.modules.pacientes.model.dto.response.HistoriaClinicaResponse;
import java.util.List;
import java.util.Optional;

public interface HistoriaClinicaService {
    List<HistoriaClinicaResponse> findAll();
    HistoriaClinicaResponse findById(Integer id);
    Optional<HistoriaClinicaResponse> findByPacienteId(Integer idPaciente);
    HistoriaClinicaResponse create(HistoriaClinicaRequest request);
    HistoriaClinicaResponse update(Integer id, HistoriaClinicaRequest request);
    void archivarHistoria(Integer id);
    void activarHistoria(Integer id);
}