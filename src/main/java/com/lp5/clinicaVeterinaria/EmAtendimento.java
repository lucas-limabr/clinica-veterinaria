package com.lp5.clinicaVeterinaria;

public class EmAtendimento extends SituacaoAtendimento {
    private static EmAtendimento emAtendimento = new EmAtendimento();

    private EmAtendimento() {
    }

    public static EmAtendimento getSituacaoAtendimento() {
        return emAtendimento;
    }

    public boolean finalizar(Atendimento atendimento) {
        atendimento.setSituacaoAtendimento(Finalizado.getSituacaoAtendimento());
        for(Subscriber item : atendimento)
        {
            item.update(Finalizado.getSituacaoAtendimento(), atendimento);
        }
        return true;
    }
}
