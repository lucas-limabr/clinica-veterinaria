package com.lp5.clinicaVeterinaria;

import lombok.AllArgsConstructor;

import java.math.BigDecimal;

@AllArgsConstructor
public abstract class ServicosDecorator implements Servico {

    private Servico servico;

    protected abstract BigDecimal getValorAdicional(BigDecimal valorBase);

    protected abstract String getDescricaoDecorator();

    @Override
    public BigDecimal valorTotal() {
        BigDecimal valorBase = this.servico.valorTotal();
        return this.getValorAdicional(valorBase);
    }

    @Override
    public String getDescricao() {
        return this.servico.getDescricao() + " + "+ this.getDescricaoDecorator();
    }
}
