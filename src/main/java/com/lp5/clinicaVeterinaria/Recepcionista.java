package com.lp5.clinicaVeterinaria;

public class Recepcionista extends Funcionario implements SubscriberAtendFinalizado {

    public Recepcionista(String nome, String cargo) {
        super(nome, cargo);
    }

    @Override
    public void updateAtendFinalizado(Atendimento atendimento) {
        this.ultimaNotificacao = "Olá " + this.getNome() + "! O atendimento de número " + atendimento.getId() + " associado ao cliente " + atendimento.getTutor().getNome() + " foi finalizado";
    }
}
