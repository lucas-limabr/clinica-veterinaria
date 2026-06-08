package com.lp5.clinicaVeterinaria;

import java.math.BigDecimal;

public class DescontoFixo implements CalculoCommand {
    @Override
    public BigDecimal calcula(BigDecimal valorBase, BigDecimal valorServico) {
        return valorBase.subtract(valorServico);
    }
}
