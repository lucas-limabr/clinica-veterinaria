package com.lp5.clinicaVeterinaria;

public class Dinheiro implements IFormaPagamento{
    @Override
    public String processarPagamento() {
        return "Pagamento realizado com dinheiro";
    }
}
