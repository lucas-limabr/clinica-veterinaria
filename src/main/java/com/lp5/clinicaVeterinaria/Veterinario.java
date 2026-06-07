package com.lp5.clinicaVeterinaria;

import lombok.Data;

public class Veterinario extends Funcionario implements SubscriberAtendCancelado {
    public Veterinario(String nome, String cargo, Funcionario setorSuperior) {
        super(nome, cargo);
        super.responsabilidadeFuncional.add(EmAtendimento.getSituacaoAtendimento());
        super.responsabilidadeFuncional.add(Finalizado.getSituacaoAtendimento());
        super.setorSuperior = setorSuperior;
    }

    @Override
    public void updateAtendCancelado(Atendimento atendimento) {
        this.ultimaNotificacao = "Olá " + this.getNome() + "! O atendimento de número " + atendimento.getId() + " associado ao cliente " + atendimento.getTutor().getNome() + " foi cancelado";
    }

    @Override
    public String getDescricaoSetor() {
        return "Setor responsável: Veterinário";
    }
}
