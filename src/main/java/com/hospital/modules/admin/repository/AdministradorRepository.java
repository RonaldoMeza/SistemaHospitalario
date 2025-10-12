package com.hospital.modules.admin.repository;

import com.hospital.modules.admin.model.Administrador;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface AdministradorRepository extends JpaRepository<Administrador, Long> {

    /**
     * Busca un administrador por su dirección de correo electrónico.
     * @param email El email del administrador a buscar.
     * @return Un Optional que contiene el administrador si se encuentra, o vacío si no.
     */
    Optional<Administrador> findByEmail(String email);
}
