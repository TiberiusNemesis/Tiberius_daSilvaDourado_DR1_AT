package com.infnet.hospital.controller;

import static org.hamcrest.Matchers.is;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.delete;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.infnet.hospital.entity.Paciente;
import com.infnet.hospital.repository.PacienteRepository;
import java.time.LocalDate;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.http.MediaType;
import org.springframework.test.context.ActiveProfiles;
import org.springframework.test.web.servlet.MockMvc;

/**
 * Exercise 11: integration tests exercising the Paciente API end-to-end
 * (controller -> service -> repository -> H2), validating HTTP status, JSON
 * structure and data persistence.
 */
@SpringBootTest
@AutoConfigureMockMvc
@ActiveProfiles("test")
class PacienteIntegrationTest {

    @Autowired
    private MockMvc mockMvc;

    @Autowired
    private ObjectMapper objectMapper;

    @Autowired
    private PacienteRepository pacienteRepository;

    @BeforeEach
    void cleanDatabase() {
        pacienteRepository.deleteAll();
    }

    private Paciente novoPaciente() {
        return new Paciente("João Silva", "33333333333", LocalDate.of(1985, 3, 12), "21999990001");
    }

    // Test 1: register a patient through the API.
    @Test
    void deveCadastrarPaciente() throws Exception {
        mockMvc.perform(post("/pacientes")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(novoPaciente())))
                .andExpect(status().isCreated())
                .andExpect(jsonPath("$.id").isNotEmpty())
                .andExpect(jsonPath("$.nome", is("João Silva")))
                .andExpect(jsonPath("$.cpf", is("33333333333")));

        // Persistence check.
        org.assertj.core.api.Assertions.assertThat(pacienteRepository.count()).isEqualTo(1);
    }

    // Registering the same CPF twice must return 409 Conflict, not 500.
    @Test
    void naoDeveCadastrarPacienteComCpfDuplicado() throws Exception {
        String payload = objectMapper.writeValueAsString(novoPaciente());

        mockMvc.perform(post("/pacientes")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(payload))
                .andExpect(status().isCreated());

        mockMvc.perform(post("/pacientes")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(payload))
                .andExpect(status().isConflict())
                .andExpect(jsonPath("$.status", is(409)));

        // Only the first insert persisted.
        org.assertj.core.api.Assertions.assertThat(pacienteRepository.count()).isEqualTo(1);
    }

    // Test 2: fetch the registered patient.
    @Test
    void deveBuscarPacienteCadastrado() throws Exception {
        Paciente salvo = pacienteRepository.save(novoPaciente());

        mockMvc.perform(get("/pacientes/{id}", salvo.getId()))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.id", is(salvo.getId().intValue())))
                .andExpect(jsonPath("$.nome", is("João Silva")));
    }

    // Test 3: list all patients.
    @Test
    void deveListarPacientes() throws Exception {
        pacienteRepository.save(novoPaciente());
        pacienteRepository.save(
                new Paciente("Maria Oliveira", "44444444444", LocalDate.of(1990, 7, 25), "21999990002"));

        mockMvc.perform(get("/pacientes"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.length()", is(2)))
                .andExpect(jsonPath("$[0].nome", is("João Silva")))
                .andExpect(jsonPath("$[1].nome", is("Maria Oliveira")));
    }

    // Test 4: delete a patient.
    @Test
    void deveExcluirPaciente() throws Exception {
        Paciente salvo = pacienteRepository.save(novoPaciente());

        mockMvc.perform(delete("/pacientes/{id}", salvo.getId()))
                .andExpect(status().isNoContent());

        org.assertj.core.api.Assertions.assertThat(pacienteRepository.existsById(salvo.getId())).isFalse();
    }
}
