package com.lp5.clinicaVeterinaria;

public abstract class SituacaoAtendimento {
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
}
