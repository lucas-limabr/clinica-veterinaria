package com.lp5.clinicaVeterinaria;

import java.math.BigDecimal;
import java.math.RoundingMode;

public class AcrescimoFixo implements CalculoCommand {
    @Override
    public BigDecimal calcula(BigDecimal valorBase, BigDecimal valorServico) {
        return valorBase.add(valorServico).setScale(2, RoundingMode.HALF_UP);
    }
}
