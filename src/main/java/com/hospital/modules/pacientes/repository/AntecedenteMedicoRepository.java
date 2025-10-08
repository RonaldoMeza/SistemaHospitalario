// AntecedenteMedicoRepository.java
package com.hospital.modules.pacientes.repository;

import com.hospital.modules.pacientes.model.entity.AntecedenteMedicoEntity;
import com.hospital.modules.pacientes.model.entity.HistoriaClinicaEntity;
import com.hospital.modules.pacientes.model.enums.TipoAntecedente;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.util.List;

@Repository
public interface AntecedenteMedicoRepository extends JpaRepository<AntecedenteMedicoEntity, Integer> {
    List<AntecedenteMedicoEntity> findByHistoriaClinica(HistoriaClinicaEntity historiaClinica);
    List<AntecedenteMedicoEntity> findByTipo(TipoAntecedente tipo);
    List<AntecedenteMedicoEntity> findByHistoriaClinicaPacienteIdPaciente(Integer idPaciente);
}