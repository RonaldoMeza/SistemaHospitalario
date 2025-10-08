// PacienteEntity.java - CORREGIDA
package com.hospital.modules.pacientes.model.entity;

import com.hospital.modules.pacientes.model.enums.EstadoPaciente;
import com.hospital.modules.pacientes.model.enums.Sexo;
import jakarta.persistence.*;
import lombok.Data;
import java.time.LocalDate;
import java.time.LocalDateTime;

@Entity
@Table(name = "paciente")
@Data
public class PacienteEntity {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer idPaciente;
    
    @Column(unique = true, nullable = false, length = 20)
    private String dni;
    
    @Column(nullable = false, length = 100)
    private String nombres;
    
    @Column(nullable = false, length = 100)
    private String apellidos;
    
    @Column(nullable = false)
    private LocalDate fechaNacimiento;
    
    @Enumerated(EnumType.STRING)
    @Column(nullable = false, length = 10)
    private Sexo sexo;
    
    @Column(length = 200)
    private String direccion;
    
    @Column(length = 15)
    private String telefono;
    
    @Column(length = 100)
    private String correo;
    
    @Enumerated(EnumType.STRING)
    @Column(nullable = false, length = 10)
    private EstadoPaciente estado = EstadoPaciente.ACTIVO;
    
    @Column(updatable = false)
    private LocalDateTime fechaRegistro = LocalDateTime.now();
    
    private LocalDateTime fechaActualizacion = LocalDateTime.now();
    
    @PreUpdate
    protected void onUpdate() {
        this.fechaActualizacion = LocalDateTime.now();
    }
}