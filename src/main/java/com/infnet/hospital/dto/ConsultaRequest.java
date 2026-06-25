package com.infnet.hospital.dto;

import jakarta.validation.constraints.NotNull;
import java.time.LocalDateTime;

/**
 * Exercise 8: payload to register an appointment, referencing the patient and
 * doctor by their identifiers.
 */
public class ConsultaRequest {

    @NotNull(message = "pacienteId is required")
    private Long pacienteId;

    @NotNull(message = "medicoId is required")
    private Long medicoId;

    private LocalDateTime dataConsulta;

    private String observacoes;

    public Long getPacienteId() {
        return pacienteId;
    }

    public void setPacienteId(Long pacienteId) {
        this.pacienteId = pacienteId;
    }

    public Long getMedicoId() {
        return medicoId;
    }

    public void setMedicoId(Long medicoId) {
        this.medicoId = medicoId;
    }

    public LocalDateTime getDataConsulta() {
        return dataConsulta;
    }

    public void setDataConsulta(LocalDateTime dataConsulta) {
        this.dataConsulta = dataConsulta;
    }

    public String getObservacoes() {
        return observacoes;
    }

    public void setObservacoes(String observacoes) {
        this.observacoes = observacoes;
    }
}
