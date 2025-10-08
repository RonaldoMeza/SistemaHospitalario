// HistoriaClinicaRepository.java
package com.hospital.modules.pacientes.repository;

import com.hospital.modules.pacientes.model.entity.HistoriaClinicaEntity;
import com.hospital.modules.pacientes.model.entity.PacienteEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.util.Optional;

@Repository
public interface HistoriaClinicaRepository extends JpaRepository<HistoriaClinicaEntity, Integer> {
    Optional<HistoriaClinicaEntity> findByPaciente(PacienteEntity paciente);
    Optional<HistoriaClinicaEntity> findByPacienteIdPaciente(Integer idPaciente);
    boolean existsByPaciente(PacienteEntity paciente);
}