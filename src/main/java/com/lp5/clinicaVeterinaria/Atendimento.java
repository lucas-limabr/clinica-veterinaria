package com.lp5.clinicaVeterinaria;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;

@AllArgsConstructor
@NoArgsConstructor
@Data
public class Atendimento implements Servico {
    private BigDecimal valorTotal;

    public boolean agendar()
    {
        return false;
    }

    public boolean cancelar()
    {
        return false;
    }

    public boolean atender()
    {
        return false;
    }

    public boolean finalizar()
    {
        return false;
    }

    @Override
    public BigDecimal valorFinal() {
        return null;
    }

    @Override
    public String getDescricao() {
        return "";
    }
}
