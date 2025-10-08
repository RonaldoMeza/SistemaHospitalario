// HistoriaClinicaEntity.java - CORREGIDA
package com.hospital.modules.pacientes.model.entity;

import com.hospital.modules.pacientes.model.enums.EstadoHistoriaClinica;
import jakarta.persistence.*;
import lombok.Data;
import java.time.LocalDateTime;

@Entity
@Table(name = "historiaclinica")
@Data
public class HistoriaClinicaEntity {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer idHistoria;
    
    @OneToOne
    @JoinColumn(name = "idPaciente", nullable = false, unique = true)
    private PacienteEntity paciente;
    
    @Column(nullable = false, updatable = false)
    private LocalDateTime fechaApertura = LocalDateTime.now();
    
    @Column(columnDefinition = "TEXT")
    private String observaciones;
    
    @Enumerated(EnumType.STRING)
    @Column(nullable = false, length = 10)
    private EstadoHistoriaClinica estado = EstadoHistoriaClinica.ACTIVA;
}