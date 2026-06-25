package com.infnet.hospital.dto;

/**
 * Exercise 9: read-only projection for the "doctors ranked by number of
 * appointments" report.
 */
public interface MedicoRanking {

    Long getId();

    String getNome();

    String getEspecialidade();

    Long getTotalConsultas();
}
