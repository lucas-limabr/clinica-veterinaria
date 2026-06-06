package com.lp5.clinicaVeterinaria;

public class Pix implements IFormaPagamento{
    @Override
    public String processarPagamento() {
        return "Pagamento processado via Pix";
    }
}
