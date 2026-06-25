package com.infnet.hospital.controller;

import com.infnet.hospital.dto.ConsultaRequest;
import com.infnet.hospital.entity.Consulta;
import com.infnet.hospital.service.ConsultaService;
import jakarta.validation.Valid;
import java.net.URI;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

/**
 * Exercise 8: Consulta endpoint.
 */
@RestController
@RequestMapping("/consultas")
public class ConsultaController {

    private final ConsultaService consultaService;

    public ConsultaController(ConsultaService consultaService) {
        this.consultaService = consultaService;
    }

    @PostMapping
    public ResponseEntity<Consulta> cadastrar(@Valid @RequestBody ConsultaRequest request) {
        Consulta salva = consultaService.cadastrar(request);
        return ResponseEntity.created(URI.create("/consultas/" + salva.getId())).body(salva);
    }
}
