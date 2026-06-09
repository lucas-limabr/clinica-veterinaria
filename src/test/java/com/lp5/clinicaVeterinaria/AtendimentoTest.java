package com.lp5.clinicaVeterinaria;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.math.BigDecimal;
import java.time.LocalDate;

import static org.junit.jupiter.api.Assertions.*;


class AtendimentoTest {

    Atendimento atendimento;
    IFormaPagamento cartaoCredito;
    IFormaPagamento pix;
    IFormaPagamento dinheiro;
    Tutor tutor;
    Veterinario veterinario;
    Recepcionista recepcionista;

    ItemServico itemServico;
    Animal animal;
    ServicoVeterinario servicoVeterinario;
    AtendDomiciliar atendDomiciliar;
    Banho banho;

    AcrescimoFixo acrescimoFixo;
    AcrescimoPercentual acrescimoPercentual;
    DescontoFixo descontoFixo;
    DescontoPercentual descontoPercentual;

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
        assertTrue(atendimento.addSubscriber(tutor));
    }

    @Test
    void deveTornarVeterinarioAssinanteDaAcaoAtendimentoCancelado() {
        assertTrue(atendimento.addSubscriber(veterinario));
    }

    @Test
    void deveTornarRecepcionistaAssinanteDaAcaoAtendimentoFinalizado() {
        assertTrue(atendimento.addSubscriber(recepcionista));
    }

    @Test
    void deveNotificarTutorQuandoAtendimentoIniciado() {
        atendimento.addSubscriber(tutor);
        atendimento.atender();
        assertEquals("Olá cliente Lucas! O seu atendimento de número 1 foi iniciado", tutor.getUltimaNotificacao());
    }

    @Test
    void naoDeveNotificarVeterinarioQuandoAtendimentoIniciado() {
        atendimento.addSubscriber(veterinario);
        atendimento.atender();
        assertNull(veterinario.getUltimaNotificacao());
    }

    @Test
    void naoDeveNotificarRecepcionistaQuandoAtendimentoIniciado() {
        atendimento.addSubscriber(recepcionista);
        atendimento.atender();
        assertNull(recepcionista.getUltimaNotificacao());
    }

    @Test
    void deveNotificarVeterinarioQuandoAtendimentoCancelado() {
        atendimento.addSubscriber(veterinario);
        atendimento.cancelar();
        assertEquals("Olá Luis! O atendimento de número 1 associado ao cliente Lucas foi cancelado", veterinario.getUltimaNotificacao());
    }

    @Test
    void deveNotificarRecepcionistaQuandoAtendimentoConcluido() {
        atendimento.addSubscriber(recepcionista);
        atendimento.atender();
        atendimento.finalizar();
        assertEquals("Olá Maria! O atendimento de número 1 associado ao cliente Lucas foi finalizado", recepcionista.getUltimaNotificacao());
    }

    @Test
    void naoDeveNotificarTutorQuandoAEleNaoEMaisAssinante() {
        atendimento.addSubscriber(tutor);
        atendimento.removeSubscriber(tutor);
        atendimento.atender();
        assertNull(tutor.getUltimaNotificacao());
    }

    //DECORATOR
    @Test
    void deveRetornarValorTotalDeUmAtendimentoSemServicoExtra() {
        servicoVeterinario = new ServicoVeterinario("Cirurgia de castração", new BigDecimal("200.0"));
        animal = new Animal("Bita", "Fox paulistinha", "cachorro", 10.0, 50, false);
        itemServico = new ItemServico(veterinario, servicoVeterinario, animal, atendimento);
        assertEquals(new BigDecimal("200.0"), atendimento.getValorTotal());
    }

    @Test
    void deveRetornarValorTotalAtendimentoComServicoAtendDomiciliar() {
        servicoVeterinario = new ServicoVeterinario("Cirurgia de castração", new BigDecimal("200.0"));
        animal = new Animal("Bita", "Fox paulistinha", "cachorro", 10.0, 50, false);
        itemServico = new ItemServico(veterinario, servicoVeterinario, animal, atendimento);

        atendDomiciliar = new AtendDomiciliar(atendimento);
        acrescimoFixo = new AcrescimoFixo();
        atendDomiciliar.setTaxa(new BigDecimal("20.0"));
        atendDomiciliar.setCalculoCommand(acrescimoFixo);

        assertEquals(new BigDecimal("220.00"), atendDomiciliar.valorTotal());
    }

    @Test
    void deveRetornarValorTotalAtendimentoComServicoDeBanho() {
        servicoVeterinario = new ServicoVeterinario("Cirurgia de castração", new BigDecimal("200.0"));
        animal = new Animal("Bita", "Fox paulistinha", "cachorro", 10.0, 50, false);
        itemServico = new ItemServico(veterinario, servicoVeterinario, animal, atendimento);

        banho = new Banho(atendimento);
        acrescimoFixo = new AcrescimoFixo();
        banho.setValor(new BigDecimal("15.0"));
        banho.setCalculoCommand(acrescimoFixo);

        assertEquals(new BigDecimal("215.00"), banho.valorTotal());
    }

    @Test
    void deveRetornarValorTotalAtendimentoComServicoAtendDomiciliarEBanho() {
        servicoVeterinario = new ServicoVeterinario("Cirurgia de castração", new BigDecimal("200.0"));
        animal = new Animal("Bita", "Fox paulistinha", "cachorro", 10.0, 50, false);
        itemServico = new ItemServico(veterinario, servicoVeterinario, animal, atendimento);

        atendDomiciliar = new AtendDomiciliar(atendimento);
        banho = new Banho(atendDomiciliar);
        atendDomiciliar.setTaxa(new BigDecimal("20.0"));
        banho.setValor(new BigDecimal("10.0"));
        acrescimoFixo = new AcrescimoFixo();
        banho.setCalculoCommand(acrescimoFixo);
        atendDomiciliar.setCalculoCommand(acrescimoFixo);

        assertEquals(new BigDecimal("230.00"), banho.valorTotal());
    }

    @Test
    void deveRetornarDescricaoAtendimentoComServicoAtendDomiciliarEBanho() {
        servicoVeterinario = new ServicoVeterinario("Cirurgia de castração", new BigDecimal("200.0"));
        animal = new Animal("Bita", "Fox paulistinha", "cachorro", 10.0, 50, false);
        itemServico = new ItemServico(veterinario, servicoVeterinario, animal, atendimento);

        atendDomiciliar = new AtendDomiciliar(atendimento);
        banho = new Banho(atendDomiciliar);
        atendDomiciliar.setTaxa(new BigDecimal("20.0"));
        banho.setValor(new BigDecimal("10.0"));
        acrescimoFixo = new AcrescimoFixo();
        banho.setCalculoCommand(acrescimoFixo);
        atendDomiciliar.setCalculoCommand(acrescimoFixo);

        assertEquals("Cirurgia de castração  + Atendimento domiciliar + Banho pós-consulta", banho.getDescricao());
    }

    //COMMAND
    @Test
    void deveCalcularCorretamenteAcrescimoPercentual() {
        BigDecimal valorBase = new BigDecimal("100.0");
        BigDecimal acrescimo = new BigDecimal("0.10");

        acrescimoPercentual = new AcrescimoPercentual();
        atendDomiciliar = new AtendDomiciliar(atendimento);
        atendDomiciliar.setTaxa(acrescimo);
        atendDomiciliar.setCalculoCommand(acrescimoPercentual);
        assertEquals(new BigDecimal("110.00"), atendDomiciliar.getValorAdicional(valorBase));
    }

    @Test
    void deveCalcularCorretamenteAcrescimoFixo() {
        BigDecimal valorBase = new BigDecimal("100.0");
        BigDecimal acrescimo = new BigDecimal("15.0");

        acrescimoFixo = new AcrescimoFixo();
        atendDomiciliar = new AtendDomiciliar(atendimento);
        atendDomiciliar.setTaxa(acrescimo);
        atendDomiciliar.setCalculoCommand(acrescimoFixo);
        assertEquals(new BigDecimal("115.00"), atendDomiciliar.getValorAdicional(valorBase));
    }

    @Test
    void deveCalcularCorretamenteDescontoPercentualQuandoAnimalAdotado() {
        servicoVeterinario = new ServicoVeterinario("Cirurgia de castração", new BigDecimal("200.0"));
        animal = new Animal("Bita", "Fox paulistinha", "cachorro", 10.0, 50, true);
        animal.setDescontoAnimalAdotado(new BigDecimal("0.10"));

        itemServico = new ItemServico(veterinario, servicoVeterinario, animal, atendimento);
        descontoPercentual = new DescontoPercentual();
        atendimento.setCalculoCommand(descontoPercentual);

        assertEquals(new BigDecimal("180.00"), atendimento.valorTotal());
    }

    @Test
    void deveCalcularCorretamenteDescontoFixoQuandoAnimalAdotado() {
        servicoVeterinario = new ServicoVeterinario("Cirurgia de castração", new BigDecimal("200.0"));
        animal = new Animal("Bita", "Fox paulistinha", "cachorro", 10.0, 50, true);
        animal.setDescontoAnimalAdotado(new BigDecimal("10.0"));

        itemServico = new ItemServico(veterinario, servicoVeterinario, animal, atendimento);
        descontoFixo = new DescontoFixo();
        atendimento.setCalculoCommand(descontoFixo);

        assertEquals(new BigDecimal("190.00"), atendimento.valorTotal());
    }
}