package com.lp5.clinicaVeterinaria;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class AtendimentoTest {

    Atendimento atendimento;
    IFormaPagamento cartaoCredito;
    IFormaPagamento pix;
    IFormaPagamento dinheiro;

    @BeforeEach
    void setUp() {
        atendimento = new Atendimento();
    }

    @Test
    void deveUtilizarCartaoCreditoParaPagamento()
    {
        cartaoCredito = FactoryFormaPagamento.criarFormaPagamento("CartaoCredito");
        atendimento.setFormaPagamento(cartaoCredito);
        assertEquals("Pagamento processado via Cartão de crédito", atendimento.processarPagamento());
    }

    @Test
    void deveUtilizarDinheiroParaPagamento()
    {
        dinheiro = FactoryFormaPagamento.criarFormaPagamento("Dinheiro");
        atendimento.setFormaPagamento(dinheiro);
        assertEquals("Pagamento realizado com dinheiro", atendimento.processarPagamento());
    }

    @Test
    void deveUtilizarPixParaPagamento()
    {
        pix = FactoryFormaPagamento.criarFormaPagamento("Pix");
        atendimento.setFormaPagamento(pix);
        assertEquals("Pagamento processado via Pix", atendimento.processarPagamento());
    }
}