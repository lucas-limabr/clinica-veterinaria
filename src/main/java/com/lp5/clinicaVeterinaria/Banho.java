package com.lp5.clinicaVeterinaria;

import lombok.Data;
import lombok.EqualsAndHashCode;

import java.math.BigDecimal;

@EqualsAndHashCode(callSuper = true)
@Data
public class Banho extends ServicosDecorator {
    private BigDecimal valor = new BigDecimal("10.0");
    private CalculoCommand calculoCommand;

    public Banho(Servico servico) {
        super(servico);
    }

    @Override
    protected BigDecimal getValorAdicional(BigDecimal valorBase) {
        return this.calculoCommand.calcula(valorBase, valor);
    }

    @Override
    protected String getDescricaoDecorator() {
        return "Banho pós-consulta";
    }
}
