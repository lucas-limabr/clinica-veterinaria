package com.lp5.clinicaVeterinaria;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDate;

@AllArgsConstructor
@NoArgsConstructor
@Data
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
