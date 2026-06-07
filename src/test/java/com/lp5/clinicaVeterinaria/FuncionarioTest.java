package com.lp5.clinicaVeterinaria;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class FuncionarioTest {

    Funcionario recepcionista;
    Funcionario veterinario;
    Atendimento atendimento;

    @BeforeEach
    void setUp() {
        veterinario = new Veterinario("Luis", "Veterinário", null);
        recepcionista = new Recepcionista("Maria", "Recepcionista", veterinario);
        atendimento = new Atendimento();
    }

    @Test
    void deveRetornarSetorRecepcaoResponsavelAgendarAtendimento() {
        atendimento.setSituacaoAtendimento(Agendado.getSituacaoAtendimento());
        assertEquals("Setor responsável: Recepção", recepcionista.responsavelEtapaAtendimento(atendimento));
    }

    @Test
    void deveRetornarSetorRecepcaoResponsavelCancelarAtendimento() {
        atendimento.setSituacaoAtendimento(Cancelado.getSituacaoAtendimento());
        assertEquals("Setor responsável: Recepção", recepcionista.responsavelEtapaAtendimento(atendimento));
    }

    @Test
    void deveRetornarSetorVeterinarioResponsavelCancelarAtendimento() {
        atendimento.setSituacaoAtendimento(EmAtendimento.getSituacaoAtendimento());
        assertEquals("Setor responsável: Veterinário", recepcionista.responsavelEtapaAtendimento(atendimento));
    }

    @Test
    void deveRetornarSetorVeterinarioResponsavelFinalizadoAtendimento() {
        atendimento.setSituacaoAtendimento(Finalizado.getSituacaoAtendimento());
        assertEquals("Setor responsável: Veterinário", recepcionista.responsavelEtapaAtendimento(atendimento));
    }
}