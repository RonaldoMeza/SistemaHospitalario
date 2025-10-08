// AntecedenteMedicoEntity.java
package com.hospital.modules.pacientes.model.entity;

import com.hospital.modules.pacientes.model.enums.*;
import jakarta.persistence.*;
import lombok.Data;
import java.time.LocalDate;
import java.time.LocalDateTime;

@Entity
@Table(name = "antecedentemedico")
@Data
public class AntecedenteMedicoEntity {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer idAntecedente;
    
    @ManyToOne
    @JoinColumn(name = "idHistoria", nullable = false)
    private HistoriaClinicaEntity historiaClinica;
    
    @Enumerated(EnumType.STRING)
    @Column(nullable = false, length = 20)
    private TipoAntecedente tipo;
    
    @Column(nullable = false, columnDefinition = "TEXT")
    private String descripcion;
    
    private LocalDate fechaDiagnostico;
    
    @Enumerated(EnumType.STRING)
    @Column(length = 10)
    private GravedadAntecedente gravedad;
    
    @Enumerated(EnumType.STRING)
    @Column(length = 10)
    private EstadoAntecedente estado = EstadoAntecedente.ACTIVO;
    
    @Column(updatable = false)
    private LocalDateTime fechaRegistro = LocalDateTime.now();
}