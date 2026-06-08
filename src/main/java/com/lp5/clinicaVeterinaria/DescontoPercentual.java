package com.lp5.clinicaVeterinaria;

import java.math.BigDecimal;

public class DescontoPercentual implements CalculoCommand {
    @Override
    public BigDecimal calcula(BigDecimal valorBase, BigDecimal valorServico) {
        return valorBase.multiply(valorServico);
    }
}
