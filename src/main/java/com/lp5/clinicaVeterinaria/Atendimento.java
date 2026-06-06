package com.lp5.clinicaVeterinaria;

import java.math.BigDecimal;

public class Atendimento implements Servico {
    private BigDecimal valorTotal;

    public boolean agendar()
    {
        return false;
    }

    public boolean cancelar()
    {
        return false;
    }

    public boolean atender()
    {
        return false;
    }

    public boolean finalizar()
    {
        return false;
    }

    @Override
    public BigDecimal valorFinal() {
        return null;
    }

    @Override
    public String getDescricao() {
        return "";
    }
}
