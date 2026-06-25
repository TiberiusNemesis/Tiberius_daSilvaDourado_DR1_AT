package com.infnet.hospital.repository;

import com.infnet.hospital.dto.MedicoRanking;
import com.infnet.hospital.entity.Consulta;
import java.util.List;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

/**
 * Exercise 5: Consulta repository.
 */
public interface ConsultaRepository extends JpaRepository<Consulta, Long> {

    /**
     * Exercise 9: doctors ranked by the number of appointments performed,
     * from the highest to the lowest. Implemented as a custom JPQL query that
     * aggregates over the Medico/Consulta relationship and projects onto
     * {@link MedicoRanking}.
     */
    @Query("""
            SELECT m.id AS id,
                   m.nome AS nome,
                   m.especialidade AS especialidade,
                   COUNT(c.id) AS totalConsultas
            FROM Medico m
            LEFT JOIN m.consultas c
            GROUP BY m.id, m.nome, m.especialidade
            ORDER BY COUNT(c.id) DESC
            """)
    List<MedicoRanking> rankingPorConsultas();
}
