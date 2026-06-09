package com.lp5.clinicaVeterinaria;

public class Veterinario extends Funcionario {
    public Veterinario(String nome, String cargo) {
        super(nome, cargo);
    }

    @Override
    public void update(Cancelado cancelado, Atendimento atendimento) {
        this.ultimaNotificacao = "Olá " + this.getNome() + "! O atendimento de número " + atendimento.getId() + " associado ao cliente " + atendimento.getTutor().getNome() + " foi cancelado";
    }
}
