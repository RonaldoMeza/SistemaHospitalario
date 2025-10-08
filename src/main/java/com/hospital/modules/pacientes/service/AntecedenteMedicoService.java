// AntecedenteMedicoService.java
package com.hospital.modules.pacientes.service;

import com.hospital.modules.pacientes.model.dto.request.AntecedenteMedicoRequest;
import com.hospital.modules.pacientes.model.dto.response.AntecedenteMedicoResponse;
import java.util.List;

public interface AntecedenteMedicoService {
    List<AntecedenteMedicoResponse> findByPacienteId(Integer idPaciente); // RF3: Consultar por paciente
    List<AntecedenteMedicoResponse> findByHistoriaClinicaId(Integer idHistoria); // RF3: Consultar por historia
    AntecedenteMedicoResponse create(AntecedenteMedicoRequest request); // RF3: Registrar antecedente
    AntecedenteMedicoResponse update(Integer id, AntecedenteMedicoRequest request);
    void delete(Integer id);
}