// PacienteService.java - ACTUALIZADO
package com.hospital.modules.pacientes.service;

import com.hospital.modules.pacientes.model.dto.request.PacienteRequest;
import com.hospital.modules.pacientes.model.dto.response.PacienteResponse;
import java.util.List;

public interface PacienteService {
    List<PacienteResponse> findAll();
    List<PacienteResponse> findAllActivos(); // RF1: Consultar pacientes activos
    List<PacienteResponse> findAllInactivos();
    PacienteResponse findById(Integer id);
    PacienteResponse findByDni(String dni);
    PacienteResponse create(PacienteRequest request); // RF2: Genera historia clínica automáticamente
    PacienteResponse update(Integer id, PacienteRequest request); // RF1: Actualizar
    void desactivarPaciente(Integer id); // RF1: Desactivar (no eliminar)
    void activarPaciente(Integer id); // RF1: Reactivar
    List<PacienteResponse> searchByNombre(String nombre);
}