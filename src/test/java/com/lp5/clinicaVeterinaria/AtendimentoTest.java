package com.lp5.clinicaVeterinaria;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.time.LocalDate;
import java.time.LocalDateTime;

import static org.junit.jupiter.api.Assertions.*;

class AtendimentoTest {

    Atendimento atendimento;
    IFormaPagamento cartaoCredito;
    IFormaPagamento pix;
    IFormaPagamento dinheiro;
    Tutor tutor;
    Veterinario veterinario;
    Recepcionista recepcionista;

    @BeforeEach
    void setUp() {
        atendimento = new Atendimento();
        tutor = new Tutor("Lucas", "32856790", "kuc@gmail.com", LocalDate.of(1998, 5, 20), "12345");
        veterinario = new Veterinario("Luis", "Veterinário", null);
        recepcionista = new Recepcionista("Maria", "Recepcionista", veterinario);
        atendimento.setTutor(tutor);
    }

    //STRATEGY
    @Test
    void deveUtilizarCartaoCreditoParaPagamento() {
        cartaoCredito = FactoryFormaPagamento.criarFormaPagamento("CartaoCredito");
        atendimento.setFormaPagamento(cartaoCredito);
        assertEquals("Pagamento processado via Cartão de crédito", atendimento.processarPagamento());
    }

    @Test
    void deveUtilizarDinheiroParaPagamento() {
        dinheiro = FactoryFormaPagamento.criarFormaPagamento("Dinheiro");
        atendimento.setFormaPagamento(dinheiro);
        assertEquals("Pagamento realizado com dinheiro", atendimento.processarPagamento());
    }

    @Test
    void deveUtilizarPixParaPagamento() {
        pix = FactoryFormaPagamento.criarFormaPagamento("Pix");
        atendimento.setFormaPagamento(pix);
        assertEquals("Pagamento processado via Pix", atendimento.processarPagamento());
    }

    //STATE e SINGLETON
    @Test
    void deveSerAtendidoQuandoEstiverAgendado() {
        assertTrue(atendimento.atender());
        assertInstanceOf(EmAtendimento.class, atendimento.getSituacaoAtendimento());
    }

    @Test
    void deveSerCanceladoQuandoEstiverAgendado() {
        assertTrue(atendimento.cancelar());
        assertInstanceOf(Cancelado.class, atendimento.getSituacaoAtendimento());
    }

    @Test
    void deveSerFinalizadoQuandoEstiverEmAtendimento() {
        atendimento.setSituacaoAtendimento(EmAtendimento.getSituacaoAtendimento());
        assertTrue(atendimento.finalizar());
        assertInstanceOf(Finalizado.class, atendimento.getSituacaoAtendimento());
    }

    @Test
    void naoDeveSerFinalizadoQuandoEstiverAgendado() {
        assertFalse(atendimento.finalizar());
        assertInstanceOf(Agendado.class, atendimento.getSituacaoAtendimento());
    }

    @Test
    void naoDeveSerAgendadoQuandoEstiverEmAtendimento() {
        atendimento.setSituacaoAtendimento(EmAtendimento.getSituacaoAtendimento());
        assertFalse(atendimento.agendar());
        assertInstanceOf(EmAtendimento.class, atendimento.getSituacaoAtendimento());
    }

    @Test
    void naoDeveSerCanceladoQuandoEstiverEmAtendimento() {
        atendimento.setSituacaoAtendimento(EmAtendimento.getSituacaoAtendimento());
        assertFalse(atendimento.cancelar());
        assertInstanceOf(EmAtendimento.class, atendimento.getSituacaoAtendimento());
    }

    @Test
    void naoDeveSerAgendadoQuandoEstiverFinalizado() {
        atendimento.setSituacaoAtendimento(Finalizado.getSituacaoAtendimento());
        assertFalse(atendimento.agendar());
        assertInstanceOf(Finalizado.class, atendimento.getSituacaoAtendimento());
    }

    @Test
    void naoDeveIrParaAtendimentoQuandoEstiverFinalizado() {
        atendimento.setSituacaoAtendimento(Finalizado.getSituacaoAtendimento());
        assertFalse(atendimento.atender());
        assertInstanceOf(Finalizado.class, atendimento.getSituacaoAtendimento());
    }

    @Test
    void naoDeveSerCanceladoQuandoEstiverFinalizado() {
        atendimento.setSituacaoAtendimento(Finalizado.getSituacaoAtendimento());
        assertFalse(atendimento.cancelar());
        assertInstanceOf(Finalizado.class, atendimento.getSituacaoAtendimento());
    }

    //OBSERVER
    @Test
    void deveTornarTutorAssinanteDaAcaoEmAtendimento() {
        assertTrue(atendimento.addSubscriberEmAtendimento(tutor));
    }

    @Test
    void deveTornarVeterinarioAssinanteDaAcaoAtendimentoCancelado() {
        assertTrue(atendimento.addSubscriberAtendCancelado(veterinario));
    }

    @Test
    void deveTornarRecepcionistaAssinanteDaAcaoAtendimentoFinalizado() {
        assertTrue(atendimento.addSubscriberAtendFinalizado(recepcionista));
    }

    @Test
    void deveNotificarTutorQuandoAtendimentoIniciado() {
        atendimento.addSubscriberEmAtendimento(tutor);
        atendimento.atender();
        assertEquals("Olá cliente Lucas! O seu atendimento de número 1 foi iniciado", tutor.getUltimaNotificacao());
    }

    @Test
    void naoDeveNotificarVeterinarioQuandoAtendimentoIniciado() {
        atendimento.addSubscriberAtendCancelado(veterinario);
        atendimento.atender();
        assertNull(veterinario.getUltimaNotificacao());
    }

    @Test
    void naoDeveNotificarRecepcionistaQuandoAtendimentoIniciado() {
        atendimento.addSubscriberAtendFinalizado(recepcionista);
        atendimento.atender();
        assertNull(recepcionista.getUltimaNotificacao());
    }

    @Test
    void deveNotificarVeterinarioQuandoAtendimentoCancelado() {
        atendimento.addSubscriberAtendCancelado(veterinario);
        atendimento.cancelar();
        assertEquals("Olá Luis! O atendimento de número 1 associado ao cliente Lucas foi cancelado", veterinario.getUltimaNotificacao());
    }

    @Test
    void deveNotificarRecepcionistaQuandoAtendimentoConcluido() {
        atendimento.addSubscriberAtendFinalizado(recepcionista);
        atendimento.atender();
        atendimento.finalizar();
        assertEquals("Olá Maria! O atendimento de número 1 associado ao cliente Lucas foi finalizado", recepcionista.getUltimaNotificacao());
    }

    @Test
    void naoDeveNotificarTutorQuandoAEleNaoEMaisAssinante() {
        atendimento.addSubscriberEmAtendimento(tutor);
        atendimento.removeSubscriberEmAtendimento(tutor);
        atendimento.atender();
        assertNull(tutor.getUltimaNotificacao());
    }
}