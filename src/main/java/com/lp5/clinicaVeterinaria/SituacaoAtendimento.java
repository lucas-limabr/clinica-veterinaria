package com.lp5.clinicaVeterinaria;

public abstract class SituacaoAtendimento {
    public boolean agendar(Atendimento atendimento) {return false;}

    public boolean cancelar(Atendimento atendimento)
    {
        return false;
    }

    public boolean atender(Atendimento atendimento)
    {
        return false;
    }

    public boolean finalizar(Atendimento atendimento)
    {
        return false;
    }
}
