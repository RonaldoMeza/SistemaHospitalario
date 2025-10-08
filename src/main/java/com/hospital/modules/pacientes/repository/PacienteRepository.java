// PacienteRepository.java
package com.hospital.modules.pacientes.repository;

import com.hospital.modules.pacientes.model.entity.PacienteEntity;
import com.hospital.modules.pacientes.model.enums.EstadoPaciente;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;
import java.util.List;
import java.util.Optional;

@Repository
public interface PacienteRepository extends JpaRepository<PacienteEntity, Integer> {
    Optional<PacienteEntity> findByDni(String dni);
    List<PacienteEntity> findByEstado(EstadoPaciente estado);
    List<PacienteEntity> findByNombresContainingIgnoreCaseOrApellidosContainingIgnoreCase(String nombres, String apellidos);
    boolean existsByDni(String dni);
    
    @Query("SELECT p FROM PacienteEntity p WHERE p.correo = :correo")
    Optional<PacienteEntity> findByCorreo(String correo);
}