package com.hospital.modules.pacientes.model.dto.request;

import jakarta.validation.constraints.NotNull;
import lombok.Data;

@Data
public class HistoriaClinicaRequest {
    @NotNull(message = "El ID del paciente es requerido")
    private Integer idPaciente;
    
    private String observaciones;
}