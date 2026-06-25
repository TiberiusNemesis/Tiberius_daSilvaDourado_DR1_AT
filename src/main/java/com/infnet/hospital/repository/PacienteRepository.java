package com.infnet.hospital.repository;

import com.infnet.hospital.entity.Paciente;
import java.util.Optional;
import org.springframework.data.jpa.repository.JpaRepository;

/**
 * Exercise 3: Paciente repository.
 */
public interface PacienteRepository extends JpaRepository<Paciente, Long> {

    // Query Method (derived query) used for CPF uniqueness checks.
    Optional<Paciente> findByCpf(String cpf);
}
