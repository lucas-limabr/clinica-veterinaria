package com.lp5.clinicaVeterinaria;

import lombok.Data;
import lombok.NoArgsConstructor;

@NoArgsConstructor
@Data
public abstract class Funcionario implements Subscriber {
    protected String nome;
    protected String cargo;
    protected String ultimaNotificacao;

    public Funcionario(String nome, String cargo) {
        this.nome = nome;
        this.cargo = cargo;
    }

    @Override
    public void update(EmAtendimento emAtendimento, Atendimento atendimento) {
    }

    @Override
    public void update(Cancelado cancelado, Atendimento atendimento) {
    }

    @Override
    public void update(Finalizado finalizado, Atendimento atendimento) {
    }
}
