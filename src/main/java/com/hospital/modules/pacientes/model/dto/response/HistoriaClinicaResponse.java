package com.hospital.modules.pacientes.model.dto.response;

import lombok.Data;
import java.time.LocalDateTime;

@Data
public class HistoriaClinicaResponse {
    private Integer idHistoria;
    private Integer idPaciente;
    private String nombresPaciente;
    private String apellidosPaciente;
    private String dniPaciente;
    private LocalDateTime fechaApertura;
    private String observaciones;
    private String estado;
}