package com.hospital.modules.pacientes.model.dto.response;

import lombok.Data;
import java.time.LocalDate;
import java.time.LocalDateTime;

@Data
public class AntecedenteMedicoResponse {
    private Integer idAntecedente;
    private Integer idHistoria;
    private Integer idPaciente;
    private String tipo;
    private String descripcion;
    private LocalDate fechaDiagnostico;
    private String gravedad;
    private String estado;
    private LocalDateTime fechaRegistro;
}