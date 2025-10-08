// PacienteRequest.java
package com.hospital.modules.pacientes.model.dto.request;

import lombok.Data;
import java.time.LocalDate;

@Data
public class PacienteRequest {
    private String dni;
    private String nombres;
    private String apellidos;
    private LocalDate fechaNacimiento;
    private String sexo;
    private String direccion;
    private String telefono;
    private String correo;
}