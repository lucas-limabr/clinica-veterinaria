package com.lp5.clinicaVeterinaria;

import java.math.BigDecimal;

public interface CalculoCommand {
    BigDecimal calcula(BigDecimal valorBase, BigDecimal valorServico);
}
