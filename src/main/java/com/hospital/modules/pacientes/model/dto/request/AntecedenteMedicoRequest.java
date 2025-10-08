// AntecedenteMedicoRequest.java
package com.hospital.modules.pacientes.model.dto.request;

import com.hospital.modules.pacientes.model.enums.EstadoAntecedente;
import com.hospital.modules.pacientes.model.enums.GravedadAntecedente;
import com.hospital.modules.pacientes.model.enums.TipoAntecedente;
import jakarta.validation.constraints.NotNull;
import lombok.Data;
import java.time.LocalDate;

@Data
public class AntecedenteMedicoRequest {
    @NotNull(message = "El ID de historia clínica es requerido")
    private Integer idHistoria;
    
    @NotNull(message = "El tipo de antecedente es requerido")
    private TipoAntecedente tipo;
    
    @NotNull(message = "La descripción es requerida")
    private String descripcion;
    
    private LocalDate fechaDiagnostico;
    private GravedadAntecedente gravedad;
    private EstadoAntecedente estado = EstadoAntecedente.ACTIVO;
}