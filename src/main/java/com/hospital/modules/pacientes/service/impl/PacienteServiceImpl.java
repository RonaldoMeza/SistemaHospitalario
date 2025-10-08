// PacienteServiceImpl.java - MEJORADO
package com.hospital.modules.pacientes.service.impl;

import com.hospital.modules.pacientes.model.dto.request.HistoriaClinicaRequest;
import com.hospital.modules.pacientes.model.dto.request.PacienteRequest;
import com.hospital.modules.pacientes.model.dto.response.PacienteResponse;
import com.hospital.modules.pacientes.model.entity.PacienteEntity;
import com.hospital.modules.pacientes.model.enums.EstadoPaciente;
import com.hospital.modules.pacientes.repository.PacienteRepository;
import com.hospital.modules.pacientes.service.HistoriaClinicaService;
import com.hospital.modules.pacientes.service.PacienteService;
import lombok.RequiredArgsConstructor;
import org.modelmapper.ModelMapper;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class PacienteServiceImpl implements PacienteService {
    
    private final PacienteRepository pacienteRepository;
    private final HistoriaClinicaService historiaClinicaService;
    private final ModelMapper modelMapper;
    
    @Override
    public List<PacienteResponse> findAll() {
        return pacienteRepository.findAll().stream()
                .map(this::convertToResponse)
                .collect(Collectors.toList());
    }
    
    @Override
    public List<PacienteResponse> findAllActivos() {
        return pacienteRepository.findByEstado(EstadoPaciente.ACTIVO).stream()
                .map(this::convertToResponse)
                .collect(Collectors.toList());
    }

    @Override
    public List<PacienteResponse> findAllInactivos() {
        return pacienteRepository.findByEstado(EstadoPaciente.INACTIVO).stream()
                .map(this::convertToResponse)
                .collect(Collectors.toList());
    }
    
    @Override
    public PacienteResponse findById(Integer id) {
        PacienteEntity paciente = pacienteRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Paciente no encontrado con ID: " + id));
        return convertToResponse(paciente);
    }
    
    @Override
    public PacienteResponse findByDni(String dni) {
        PacienteEntity paciente = pacienteRepository.findByDni(dni)
                .orElseThrow(() -> new RuntimeException("Paciente no encontrado con DNI: " + dni));
        return convertToResponse(paciente);
    }
    
    @Override
    @Transactional
    public PacienteResponse create(PacienteRequest request) {
        // Validar que no exista paciente con mismo DNI
        if (pacienteRepository.existsByDni(request.getDni())) {
            throw new RuntimeException("Ya existe un paciente con el DNI: " + request.getDni());
        }
        
        // Crear paciente
        PacienteEntity paciente = modelMapper.map(request, PacienteEntity.class);
        PacienteEntity savedPaciente = pacienteRepository.save(paciente);
        
        // RF2: Generar automáticamente historia clínica
        crearHistoriaClinicaAutomatica(savedPaciente);
        
        return convertToResponse(savedPaciente);
    }
    
    @Override
    @Transactional
    public PacienteResponse update(Integer id, PacienteRequest request) {
        PacienteEntity paciente = pacienteRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Paciente no encontrado con ID: " + id));
        
        // Validar que el DNI no esté duplicado (si se cambió)
        if (!paciente.getDni().equals(request.getDni()) && 
            pacienteRepository.existsByDni(request.getDni())) {
            throw new RuntimeException("Ya existe otro paciente con el DNI: " + request.getDni());
        }
        
        modelMapper.map(request, paciente);
        PacienteEntity updated = pacienteRepository.save(paciente);
        return convertToResponse(updated);
    }
    
    // RF1: Desactivar paciente (no eliminar)
    @Override
    @Transactional
    public void desactivarPaciente(Integer id) {
        PacienteEntity paciente = pacienteRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Paciente no encontrado con ID: " + id));
        paciente.setEstado(EstadoPaciente.INACTIVO);
        pacienteRepository.save(paciente);
    }
    
    // RF1: Activar paciente
    @Override
    @Transactional
    public void activarPaciente(Integer id) {
        PacienteEntity paciente = pacienteRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Paciente no encontrado con ID: " + id));
        paciente.setEstado(EstadoPaciente.ACTIVO);
        pacienteRepository.save(paciente);
    }
    
    @Override
    public List<PacienteResponse> searchByNombre(String nombre) {
        List<PacienteEntity> pacientes = pacienteRepository
                .findByNombresContainingIgnoreCaseOrApellidosContainingIgnoreCase(nombre, nombre);
        return pacientes.stream()
                .map(this::convertToResponse)
                .collect(Collectors.toList());
    }
    
    // RF2: Método privado para crear historia clínica automáticamente
    // En PacienteServiceImpl.java - REEMPLAZA el método crearHistoriaClinicaAutomatica
    private void crearHistoriaClinicaAutomatica(PacienteEntity paciente) {
        HistoriaClinicaRequest historiaRequest = new HistoriaClinicaRequest();
        historiaRequest.setIdPaciente(paciente.getIdPaciente());
        historiaRequest.setObservaciones("Historia clínica creada automáticamente al registrar al paciente");
        
        // Esto asegura que se use la lógica de validación del Service
        try {
            historiaClinicaService.create(historiaRequest);
        } catch (RuntimeException e) {
            // Si ya existe una historia, no hacemos nada
            if (!e.getMessage().contains("ya tiene una historia clínica")) {
                throw e;
            }
        }
    }
    
    private PacienteResponse convertToResponse(PacienteEntity entity) {
        return modelMapper.map(entity, PacienteResponse.class);
    }
}