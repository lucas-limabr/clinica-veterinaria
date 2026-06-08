package com.lp5.clinicaVeterinaria;

import lombok.Data;
import lombok.EqualsAndHashCode;

import java.math.BigDecimal;

@EqualsAndHashCode(callSuper = true)
@Data
public class AtendDomiciliar extends ServicosDecorator {
    private BigDecimal taxa = new BigDecimal("20.00");
    private CalculoCommand calculoCommand;

    public AtendDomiciliar(Servico servico) {
        super(servico);
    }

    @Override
    protected BigDecimal getValorAdicional(BigDecimal valorBase) {
        return this.calculoCommand.calcula(valorBase, taxa);
    }

    @Override
    protected String getDescricaoDecorator() {
        return "Atendimento domiciliar";
    }
}
