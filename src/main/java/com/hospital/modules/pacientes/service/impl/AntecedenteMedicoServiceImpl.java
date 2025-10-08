// AntecedenteMedicoServiceImpl.java
package com.hospital.modules.pacientes.service.impl;

import com.hospital.modules.pacientes.model.dto.request.AntecedenteMedicoRequest;
import com.hospital.modules.pacientes.model.dto.response.AntecedenteMedicoResponse;
import com.hospital.modules.pacientes.model.entity.AntecedenteMedicoEntity;
import com.hospital.modules.pacientes.model.entity.HistoriaClinicaEntity;
import com.hospital.modules.pacientes.repository.AntecedenteMedicoRepository;
import com.hospital.modules.pacientes.repository.HistoriaClinicaRepository;
import com.hospital.modules.pacientes.service.AntecedenteMedicoService;
import lombok.RequiredArgsConstructor;
import org.modelmapper.ModelMapper;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class AntecedenteMedicoServiceImpl implements AntecedenteMedicoService {
    
    private final AntecedenteMedicoRepository antecedenteMedicoRepository;
    private final HistoriaClinicaRepository historiaClinicaRepository;
    private final ModelMapper modelMapper;
    
    // RF3: Consultar antecedentes por ID de paciente
    @Override
    public List<AntecedenteMedicoResponse> findByPacienteId(Integer idPaciente) {
        List<AntecedenteMedicoEntity> antecedentes = 
            antecedenteMedicoRepository.findByHistoriaClinicaPacienteIdPaciente(idPaciente);
        return antecedentes.stream()
                .map(this::convertToResponse)
                .collect(Collectors.toList());
    }
    
    // RF3: Consultar antecedentes por ID de historia clínica
    @Override
    public List<AntecedenteMedicoResponse> findByHistoriaClinicaId(Integer idHistoria) {
        HistoriaClinicaEntity historia = historiaClinicaRepository.findById(idHistoria)
                .orElseThrow(() -> new RuntimeException("Historia clínica no encontrada"));
        
        List<AntecedenteMedicoEntity> antecedentes = 
            antecedenteMedicoRepository.findByHistoriaClinica(historia);
        return antecedentes.stream()
                .map(this::convertToResponse)
                .collect(Collectors.toList());
    }
    
    // RF3: Registrar nuevo antecedente médico
    @Override
    @Transactional
    public AntecedenteMedicoResponse create(AntecedenteMedicoRequest request) {
        // Validar que existe la historia clínica
        HistoriaClinicaEntity historia = historiaClinicaRepository.findById(request.getIdHistoria())
                .orElseThrow(() -> new RuntimeException("Historia clínica no encontrada"));
        
        AntecedenteMedicoEntity antecedente = modelMapper.map(request, AntecedenteMedicoEntity.class);
        antecedente.setHistoriaClinica(historia);
        
        AntecedenteMedicoEntity saved = antecedenteMedicoRepository.save(antecedente);
        return convertToResponse(saved);
    }
    
    @Override
    @Transactional
    public AntecedenteMedicoResponse update(Integer id, AntecedenteMedicoRequest request) {
        AntecedenteMedicoEntity antecedente = antecedenteMedicoRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Antecedente médico no encontrado"));
        
        modelMapper.map(request, antecedente);
        AntecedenteMedicoEntity updated = antecedenteMedicoRepository.save(antecedente);
        return convertToResponse(updated);
    }
    
    @Override
    @Transactional
    public void delete(Integer id) {
        AntecedenteMedicoEntity antecedente = antecedenteMedicoRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Antecedente médico no encontrado"));
        antecedenteMedicoRepository.delete(antecedente);
    }
    
    private AntecedenteMedicoResponse convertToResponse(AntecedenteMedicoEntity entity) {
        return modelMapper.map(entity, AntecedenteMedicoResponse.class);
    }
}