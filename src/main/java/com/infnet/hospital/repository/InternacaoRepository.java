package com.infnet.hospital.repository;

import com.infnet.hospital.entity.Internacao;
import org.springframework.data.jpa.repository.JpaRepository;

/**
 * Exercise 6: Internacao repository.
 */
public interface InternacaoRepository extends JpaRepository<Internacao, Long> {
}
