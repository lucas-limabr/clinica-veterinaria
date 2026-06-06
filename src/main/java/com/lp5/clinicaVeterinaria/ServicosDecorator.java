package com.lp5.clinicaVeterinaria;

import java.math.BigDecimal;

public abstract class ServicosDecorator implements Servico{
    protected abstract BigDecimal getValorAdicional(BigDecimal valorBase);
    protected abstract String getDescricaoDecorator();

    protected abstract BigDecimal getDesconto(BigDecimal valorBase);

    @Override
    public BigDecimal valorFinal() {
        return null;
    }

    @Override
    public String getDescricao() {
        return "";
    }
}
