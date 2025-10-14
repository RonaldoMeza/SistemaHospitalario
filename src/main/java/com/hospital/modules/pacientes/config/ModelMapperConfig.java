package com.hospital.modules.pacientes.config;

import org.modelmapper.ModelMapper;
import org.modelmapper.PropertyMap;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import com.hospital.modules.pacientes.model.dto.request.AntecedenteMedicoRequest;
import com.hospital.modules.pacientes.model.dto.request.HistoriaClinicaRequest;
import com.hospital.modules.pacientes.model.entity.AntecedenteMedicoEntity;
import com.hospital.modules.pacientes.model.entity.HistoriaClinicaEntity;

@Configuration
public class ModelMapperConfig {

    @Bean
    public ModelMapper modelMapper() {
        ModelMapper modelMapper = new ModelMapper();

        // Configuración para ignorar el idAntecedente al crear un nuevo AntecedenteMedicoEntity
        PropertyMap<AntecedenteMedicoRequest, AntecedenteMedicoEntity> antecedenteMedicoMap = new PropertyMap<AntecedenteMedicoRequest, AntecedenteMedicoEntity>() {
            @Override
            protected void configure() {
                skip(destination.getIdAntecedente());
            }
        };

        // Configuración para ignorar el idHistoria al crear una nueva HistoriaClinicaEntity
        PropertyMap<HistoriaClinicaRequest, HistoriaClinicaEntity> historiaClinicaMap = new PropertyMap<HistoriaClinicaRequest, HistoriaClinicaEntity>() {
            @Override
            protected void configure() {
                skip(destination.getIdHistoria());
            }
        };

        modelMapper.addMappings(antecedenteMedicoMap);
        modelMapper.addMappings(historiaClinicaMap);

        return modelMapper;
    }
}
