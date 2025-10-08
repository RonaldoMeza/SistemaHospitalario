package com.hospital.modules.pacientes.service.impl;

import com.hospital.modules.pacientes.model.dto.request.HistoriaClinicaRequest;
import com.hospital.modules.pacientes.model.dto.response.HistoriaClinicaResponse;
import com.hospital.modules.pacientes.model.entity.HistoriaClinicaEntity;
import com.hospital.modules.pacientes.model.entity.PacienteEntity;
import com.hospital.modules.pacientes.model.enums.EstadoHistoriaClinica;
import com.hospital.modules.pacientes.repository.HistoriaClinicaRepository;
import com.hospital.modules.pacientes.repository.PacienteRepository;
import com.hospital.modules.pacientes.service.HistoriaClinicaService;
import lombok.RequiredArgsConstructor;
import org.modelmapper.ModelMapper;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class HistoriaClinicaServiceImpl implements HistoriaClinicaService {
    
    private final HistoriaClinicaRepository historiaClinicaRepository;
    private final PacienteRepository pacienteRepository;
    private final ModelMapper modelMapper;
    
    @Override
    public List<HistoriaClinicaResponse> findAll() {
        return historiaClinicaRepository.findAll().stream()
                .map(this::convertToResponse)
                .collect(Collectors.toList());
    }
    
    @Override
    public HistoriaClinicaResponse findById(Integer id) {
        HistoriaClinicaEntity historia = historiaClinicaRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Historia clínica no encontrada con ID: " + id));
        return convertToResponse(historia);
    }
    
    @Override
    public Optional<HistoriaClinicaResponse> findByPacienteId(Integer idPaciente) {
        return historiaClinicaRepository.findByPacienteIdPaciente(idPaciente)
                .map(this::convertToResponse);
    }
    
    @Override
    @Transactional
    public HistoriaClinicaResponse create(HistoriaClinicaRequest request) {
        // Validar que el paciente existe
        PacienteEntity paciente = pacienteRepository.findById(request.getIdPaciente())
                .orElseThrow(() -> new RuntimeException("Paciente no encontrado con ID: " + request.getIdPaciente()));
        
        // Validar que el paciente no tenga ya una historia clínica
        if (historiaClinicaRepository.existsByPaciente(paciente)) {
            throw new RuntimeException("El paciente ya tiene una historia clínica registrada");
        }
        
        HistoriaClinicaEntity historia = new HistoriaClinicaEntity();
        historia.setPaciente(paciente);
        historia.setObservaciones(request.getObservaciones());
        // El estado y fecha se setean por defecto en la entidad

        HistoriaClinicaEntity saved = historiaClinicaRepository.save(historia);
        return convertToResponse(saved);
    }
    
    @Override
    @Transactional
    public HistoriaClinicaResponse update(Integer id, HistoriaClinicaRequest request) {
        HistoriaClinicaEntity historia = historiaClinicaRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Historia clínica no encontrada con ID: " + id));
        
        historia.setObservaciones(request.getObservaciones());
        
        HistoriaClinicaEntity updated = historiaClinicaRepository.save(historia);
        return convertToResponse(updated);
    }
    
    @Override
    @Transactional
    public void archivarHistoria(Integer id) {
        HistoriaClinicaEntity historia = historiaClinicaRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Historia clínica no encontrada con ID: " + id));
        historia.setEstado(EstadoHistoriaClinica.ARCHIVADA);
        historiaClinicaRepository.save(historia);
    }
    
    @Override
    @Transactional
    public void activarHistoria(Integer id) {
        HistoriaClinicaEntity historia = historiaClinicaRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Historia clínica no encontrada con ID: " + id));
        historia.setEstado(EstadoHistoriaClinica.ACTIVA);
        historiaClinicaRepository.save(historia);
    }
    
    private HistoriaClinicaResponse convertToResponse(HistoriaClinicaEntity entity) {
        HistoriaClinicaResponse response = modelMapper.map(entity, HistoriaClinicaResponse.class);
        response.setIdPaciente(entity.getPaciente().getIdPaciente());
        response.setNombresPaciente(entity.getPaciente().getNombres());
        response.setApellidosPaciente(entity.getPaciente().getApellidos());
        response.setDniPaciente(entity.getPaciente().getDni());
        return response;
    }
}