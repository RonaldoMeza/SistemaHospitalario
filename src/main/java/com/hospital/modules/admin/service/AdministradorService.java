package com.hospital.modules.admin.service;

import com.hospital.modules.admin.model.Administrador;

import java.util.Optional;

public interface AdministradorService {
    Optional<Administrador> findByEmail(String email);
    Optional<Administrador> login(String email, String password);
}
