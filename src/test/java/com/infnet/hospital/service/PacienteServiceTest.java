package com.infnet.hospital.service;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.never;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

import com.infnet.hospital.entity.Paciente;
import com.infnet.hospital.repository.PacienteRepository;
import java.time.LocalDate;
import java.util.Optional;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

/**
 * Exercise 10: unit tests for {@link PacienteService} with the repository mocked.
 */
@ExtendWith(MockitoExtension.class)
class PacienteServiceTest {

    @Mock
    private PacienteRepository pacienteRepository;

    @InjectMocks
    private PacienteService pacienteService;

    @Test
    void cadastrarShouldPersistAndReturnPaciente() {
        Paciente input = new Paciente("João Silva", "11111111111", LocalDate.of(1985, 3, 12), "21999990001");
        Paciente saved = new Paciente("João Silva", "11111111111", LocalDate.of(1985, 3, 12), "21999990001");
        saved.setId(1L);
        when(pacienteRepository.save(input)).thenReturn(saved);

        Paciente result = pacienteService.cadastrar(input);

        assertThat(result.getId()).isEqualTo(1L);
        assertThat(result.getNome()).isEqualTo("João Silva");
        verify(pacienteRepository).save(input);
    }

    @Test
    void cadastrarShouldThrowWhenCpfAlreadyExists() {
        Paciente existing = new Paciente("João Silva", "11111111111", LocalDate.of(1985, 3, 12), "21999990001");
        existing.setId(1L);
        Paciente duplicate = new Paciente("Outro Nome", "11111111111", LocalDate.of(1990, 1, 1), "21999990009");
        when(pacienteRepository.findByCpf("11111111111")).thenReturn(Optional.of(existing));

        assertThatThrownBy(() -> pacienteService.cadastrar(duplicate))
                .isInstanceOf(DuplicateResourceException.class)
                .hasMessageContaining("11111111111");

        verify(pacienteRepository, never()).save(any());
    }

    @Test
    void buscarPorIdShouldReturnPacienteWhenFound() {
        Paciente paciente = new Paciente("Maria Oliveira", "22222222222", LocalDate.of(1990, 7, 25), "21999990002");
        paciente.setId(2L);
        when(pacienteRepository.findById(2L)).thenReturn(Optional.of(paciente));

        Paciente result = pacienteService.buscarPorId(2L);

        assertThat(result.getNome()).isEqualTo("Maria Oliveira");
    }

    @Test
    void buscarPorIdShouldThrowWhenPacienteDoesNotExist() {
        when(pacienteRepository.findById(99L)).thenReturn(Optional.empty());

        assertThatThrownBy(() -> pacienteService.buscarPorId(99L))
                .isInstanceOf(ResourceNotFoundException.class)
                .hasMessageContaining("99");
    }

    @Test
    void removerShouldDeleteWhenPacienteExists() {
        when(pacienteRepository.existsById(1L)).thenReturn(true);

        pacienteService.remover(1L);

        verify(pacienteRepository).deleteById(1L);
    }

    @Test
    void removerShouldThrowAndNotDeleteWhenPacienteDoesNotExist() {
        when(pacienteRepository.existsById(99L)).thenReturn(false);

        assertThatThrownBy(() -> pacienteService.remover(99L))
                .isInstanceOf(ResourceNotFoundException.class);

        verify(pacienteRepository, never()).deleteById(any());
    }
}
