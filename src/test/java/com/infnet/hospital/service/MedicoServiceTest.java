package com.infnet.hospital.service;

import static org.assertj.core.api.Assertions.assertThat;
import static org.mockito.Mockito.when;

import com.infnet.hospital.entity.Medico;
import com.infnet.hospital.repository.ConsultaRepository;
import com.infnet.hospital.repository.MedicoRepository;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

/**
 * Exercise 10: unit test for {@link MedicoService} with the repository mocked.
 */
@ExtendWith(MockitoExtension.class)
class MedicoServiceTest {

    @Mock
    private MedicoRepository medicoRepository;

    @Mock
    private ConsultaRepository consultaRepository;

    @InjectMocks
    private MedicoService medicoService;

    @Test
    void cadastrarShouldPersistAndReturnMedico() {
        Medico input = new Medico("Dr. Carlos Mendes", "CRM-1001", "Cardiologista");
        Medico saved = new Medico("Dr. Carlos Mendes", "CRM-1001", "Cardiologista");
        saved.setId(1L);
        when(medicoRepository.save(input)).thenReturn(saved);

        Medico result = medicoService.cadastrar(input);

        assertThat(result.getId()).isEqualTo(1L);
        assertThat(result.getEspecialidade()).isEqualTo("Cardiologista");
    }
}
