package com.infnet.hospital.service;

import com.infnet.hospital.dto.ConsultaRequest;
import com.infnet.hospital.entity.Consulta;
import com.infnet.hospital.entity.Medico;
import com.infnet.hospital.entity.Paciente;
import com.infnet.hospital.repository.ConsultaRepository;
import com.infnet.hospital.repository.MedicoRepository;
import com.infnet.hospital.repository.PacienteRepository;
import org.springframework.stereotype.Service;

/**
 * Exercise 8: Consulta business operations.
 */
@Service
public class ConsultaService {

    private final ConsultaRepository consultaRepository;
    private final PacienteRepository pacienteRepository;
    private final MedicoRepository medicoRepository;

    public ConsultaService(ConsultaRepository consultaRepository,
                           PacienteRepository pacienteRepository,
                           MedicoRepository medicoRepository) {
        this.consultaRepository = consultaRepository;
        this.pacienteRepository = pacienteRepository;
        this.medicoRepository = medicoRepository;
    }

    public Consulta cadastrar(ConsultaRequest request) {
        Paciente paciente = pacienteRepository.findById(request.getPacienteId())
                .orElseThrow(() -> new ResourceNotFoundException(
                        "Paciente not found with id " + request.getPacienteId()));
        Medico medico = medicoRepository.findById(request.getMedicoId())
                .orElseThrow(() -> new ResourceNotFoundException(
                        "Medico not found with id " + request.getMedicoId()));

        Consulta consulta = new Consulta(
                request.getDataConsulta(),
                request.getObservacoes(),
                paciente,
                medico);
        return consultaRepository.save(consulta);
    }
}
