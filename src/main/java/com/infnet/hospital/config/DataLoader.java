package com.infnet.hospital.config;

import com.infnet.hospital.entity.Medico;
import com.infnet.hospital.entity.Paciente;
import com.infnet.hospital.repository.MedicoRepository;
import com.infnet.hospital.repository.PacienteRepository;
import java.time.LocalDate;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

/**
 * Exercise 7: seeds initial data (doctors and patients) on application startup.
 * Runs only when the tables are empty so restarts do not duplicate records.
 */
@Component
public class DataLoader implements CommandLineRunner {

    private final MedicoRepository medicoRepository;
    private final PacienteRepository pacienteRepository;

    public DataLoader(MedicoRepository medicoRepository, PacienteRepository pacienteRepository) {
        this.medicoRepository = medicoRepository;
        this.pacienteRepository = pacienteRepository;
    }

    @Override
    public void run(String... args) {
        if (medicoRepository.count() == 0) {
            medicoRepository.save(new Medico("Dr. Carlos Mendes", "CRM-1001", "Cardiologista"));
            medicoRepository.save(new Medico("Dra. Ana Ferreira", "CRM-1002", "Ortopedista"));
        }

        if (pacienteRepository.count() == 0) {
            pacienteRepository.save(
                    new Paciente("João Silva", "11111111111", LocalDate.of(1985, 3, 12), "21999990001"));
            pacienteRepository.save(
                    new Paciente("Maria Oliveira", "22222222222", LocalDate.of(1990, 7, 25), "21999990002"));
        }
    }
}
