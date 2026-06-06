package com.lp5.clinicaVeterinaria;

import java.util.Map;

public abstract class FactoryFormaPagamento {

    private static Map<String, IFormaPagamento> getFormasPagamento() {
        return Map.of(
                "CartaoCredito", new CartaoCredito(),
                "Dinheiro", new Dinheiro(),
                "Pix", new Pix()
        );
    }

    public static IFormaPagamento criarFormaPagamento(String pagamento) {
        if (pagamento == null) {
            throw new IllegalArgumentException("A forma de pagamento deve ser preenchida");
        }
        if (!getFormasPagamento().containsKey(pagamento)) {
            throw new IllegalArgumentException("Forma de pagamento inválido");
        }
        return getFormasPagamento().get(pagamento);
    }
}
