package com.lp5.clinicaVeterinaria;

import java.math.BigDecimal;
import java.math.RoundingMode;

public class AcrescimoPercentual implements CalculoCommand {
    @Override
    public BigDecimal calcula(BigDecimal valorBase, BigDecimal valorServico) {
        return valorBase.multiply(BigDecimal.ONE.add(valorServico)).setScale(2, RoundingMode.HALF_UP);
    }
}
