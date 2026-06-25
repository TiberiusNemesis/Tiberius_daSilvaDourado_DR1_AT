package com.infnet.hospital.controller;

import com.infnet.hospital.dto.MedicoRanking;
import com.infnet.hospital.entity.Medico;
import com.infnet.hospital.service.MedicoService;
import jakarta.validation.Valid;
import java.net.URI;
import java.util.List;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

/**
 * Exercise 8 and 9: Medico endpoints.
 */
@RestController
@RequestMapping("/medicos")
public class MedicoController {

    private final MedicoService medicoService;

    public MedicoController(MedicoService medicoService) {
        this.medicoService = medicoService;
    }

    @PostMapping
    public ResponseEntity<Medico> cadastrar(@Valid @RequestBody Medico medico) {
        Medico salvo = medicoService.cadastrar(medico);
        return ResponseEntity.created(URI.create("/medicos/" + salvo.getId())).body(salvo);
    }

    @GetMapping
    public ResponseEntity<List<Medico>> listar() {
        return ResponseEntity.ok(medicoService.listar());
    }

    // Exercise 9: doctors ranked by number of appointments performed.
    @GetMapping("/ranking-consultas")
    public ResponseEntity<List<MedicoRanking>> rankingPorConsultas() {
        return ResponseEntity.ok(medicoService.rankingPorConsultas());
    }
}
