package com.lp5.clinicaVeterinaria;

import lombok.Data;

public class Veterinario extends Funcionario implements SubscriberAtendCancelado {

    public Veterinario(String nome, String cargo) {
        super(nome, cargo);
    }

    @Override
    public void updateAtendCancelado(Atendimento atendimento) {
        this.ultimaNotificacao = "Olá " + this.getNome() + "! O atendimento de número " + atendimento.getId() + " associado ao cliente " + atendimento.getTutor().getNome() + " foi cancelado";
    }
}
