package com.infnet.hospital.repository;

import com.infnet.hospital.entity.Medico;
import java.util.Optional;
import org.springframework.data.jpa.repository.JpaRepository;

/**
 * Exercise 4: Medico repository.
 */
public interface MedicoRepository extends JpaRepository<Medico, Long> {

    Optional<Medico> findByCrm(String crm);
}
