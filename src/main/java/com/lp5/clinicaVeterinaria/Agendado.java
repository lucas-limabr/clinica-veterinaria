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
        for (Subscriber item : atendimento) {
            item.update(EmAtendimento.getSituacaoAtendimento(), atendimento);
        }
        return true;
    }

    public boolean cancelar(Atendimento atendimento) {
        atendimento.setSituacaoAtendimento(Cancelado.getSituacaoAtendimento());
        for (Subscriber item : atendimento) {
            item.update(Cancelado.getSituacaoAtendimento(), atendimento);
        }
        return true;
    }
}
