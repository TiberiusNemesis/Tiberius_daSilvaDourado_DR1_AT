package com.infnet.hospital.service;

import com.infnet.hospital.entity.Paciente;
import com.infnet.hospital.repository.PacienteRepository;
import java.util.List;
import org.springframework.stereotype.Service;

/**
 * Exercise 8: Paciente business operations.
 */
@Service
public class PacienteService {

    private final PacienteRepository pacienteRepository;

    public PacienteService(PacienteRepository pacienteRepository) {
        this.pacienteRepository = pacienteRepository;
    }

    public Paciente cadastrar(Paciente paciente) {
        pacienteRepository.findByCpf(paciente.getCpf()).ifPresent(existing -> {
            throw new DuplicateResourceException("Paciente already exists with cpf " + paciente.getCpf());
        });
        return pacienteRepository.save(paciente);
    }

    public Paciente buscarPorId(Long id) {
        return pacienteRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Paciente not found with id " + id));
    }

    public List<Paciente> listar() {
        return pacienteRepository.findAll();
    }

    public void remover(Long id) {
        if (!pacienteRepository.existsById(id)) {
            throw new ResourceNotFoundException("Paciente not found with id " + id);
        }
        pacienteRepository.deleteById(id);
    }
}
