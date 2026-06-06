package com.lp5.clinicaVeterinaria;

public class Agendado extends SituacaoAtendimento {

    private static final Agendado agendado = new Agendado();

    private Agendado() {
    }

    public static Agendado getSituacaoAtendimento() {
        return agendado;
    }

    public boolean atender(Atendimento atendimento) {
        atendimento.setSituacaoAtendimento(EmAtendimento.getSituacaoAtendimento());
        return true;
    }

    public boolean cancelar(Atendimento atendimento) {
        atendimento.setSituacaoAtendimento(Cancelado.getSituacaoAtendimento());
        return true;
    }
}
