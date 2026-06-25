package com.infnet.hospital.service;

import com.infnet.hospital.dto.MedicoRanking;
import com.infnet.hospital.entity.Medico;
import com.infnet.hospital.repository.ConsultaRepository;
import com.infnet.hospital.repository.MedicoRepository;
import java.util.List;
import org.springframework.stereotype.Service;

/**
 * Exercise 8 and 9: Medico business operations.
 */
@Service
public class MedicoService {

    private final MedicoRepository medicoRepository;
    private final ConsultaRepository consultaRepository;

    public MedicoService(MedicoRepository medicoRepository, ConsultaRepository consultaRepository) {
        this.medicoRepository = medicoRepository;
        this.consultaRepository = consultaRepository;
    }

    public Medico cadastrar(Medico medico) {
        medicoRepository.findByCrm(medico.getCrm()).ifPresent(existing -> {
            throw new DuplicateResourceException("Medico already exists with crm " + medico.getCrm());
        });
        return medicoRepository.save(medico);
    }

    public List<Medico> listar() {
        return medicoRepository.findAll();
    }

    // Exercise 9: doctors ranked by number of appointments performed.
    public List<MedicoRanking> rankingPorConsultas() {
        return consultaRepository.rankingPorConsultas();
    }
}
