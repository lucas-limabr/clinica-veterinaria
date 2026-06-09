package com.lp5.clinicaVeterinaria;

public class Recepcionista extends Funcionario {

    public Recepcionista(String nome, String cargo) {
        super(nome, cargo);
    }

    @Override
    public void update(Finalizado finalizado, Atendimento atendimento) {
        this.ultimaNotificacao = "Olá " + this.getNome() + "! O atendimento de número " + atendimento.getId() + " associado ao cliente " + atendimento.getTutor().getNome() + " foi finalizado";
    }
}
