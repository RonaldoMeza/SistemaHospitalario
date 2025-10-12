package com.hospital.modules.admin.service;

import com.hospital.modules.admin.model.Administrador;
import com.hospital.modules.admin.repository.AdministradorRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.Optional;

@Service
public class AdministradorServiceImpl implements AdministradorService {

    @Autowired
    private AdministradorRepository repository;

    @Override
    public Optional<Administrador> findByEmail(String email) {
        return repository.findByEmail(email);
    }

    /**
     * Valida las credenciales de un administrador.
     * NOTA: En una aplicación real, la contraseña debe ser cifrada.
     * @param email El email del administrador.
     * @param password La contraseña en texto plano.
     * @return Un Optional con el administrador si las credenciales son correctas.
     */
    @Override
    public Optional<Administrador> login(String email, String password) {
        Optional<Administrador> adminOptional = repository.findByEmail(email);
        if (adminOptional.isPresent()) {
            Administrador admin = adminOptional.get();
            // Comparación directa. En un caso real, usar BCryptPasswordEncoder o similar.
            if (password.equals(admin.getPassword())) {
                return Optional.of(admin);
            }
        }
        return Optional.empty();
    }
}
