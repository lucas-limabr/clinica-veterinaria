package com.lp5.clinicaVeterinaria;

import java.time.LocalDate;

public class CartaoCredito implements IFormaPagamento {
    private String numeroCartao;
    private String nomeTitular;
    private LocalDate validade;
    private String cvc;

    @Override
    public String processarPagamento() {
        return "Pagamento processado via Cartão de crédito";
    }
}
