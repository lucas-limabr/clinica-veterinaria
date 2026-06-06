package com.lp5.clinicaVeterinaria;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class FactoryFormaPagamentoTest {

    @BeforeEach
    void setUp() {
    }

    @Test
    void deveRetornarFormaPagamentoPix() {
        assertInstanceOf(Pix.class, FactoryFormaPagamento.criarFormaPagamento("Pix"));
    }

    @Test
    void deveRetornarFormaPagamentoDinheiro() {
        assertInstanceOf(Dinheiro.class, FactoryFormaPagamento.criarFormaPagamento("Dinheiro"));
    }

    @Test
    void deveRetornarFormaPagamentoCartaoCredito() {
        assertInstanceOf(CartaoCredito.class, FactoryFormaPagamento.criarFormaPagamento("CartaoCredito"));
    }

    @Test
    void deveLancarExcecaoQuandoPagamentoNaoExistir() {
        IllegalArgumentException e = assertThrows(IllegalArgumentException.class, () -> FactoryFormaPagamento.criarFormaPagamento(null));

        assertEquals("A forma de pagamento deve ser preenchida", e.getMessage());
    }

    @Test
    void deveLancarExcecaoQuandoPagamentoForInvalido() {
        IllegalArgumentException e = assertThrows(IllegalArgumentException.class, () -> FactoryFormaPagamento.criarFormaPagamento("PayPal"));

        assertEquals("Forma de pagamento inválido", e.getMessage());
    }
}