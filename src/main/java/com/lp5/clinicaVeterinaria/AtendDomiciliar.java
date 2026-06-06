package com.lp5.clinicaVeterinaria;

import java.math.BigDecimal;

public class AtendDomiciliar extends ServicosDecorator {
    @Override
    protected BigDecimal getValorAdicional(BigDecimal valorBase) {
        return null;
    }

    @Override
    protected String getDescricaoDecorator() {
        return "";
    }

    @Override
    protected BigDecimal getDesconto(BigDecimal valorBase) {
        return null;
    }
}
