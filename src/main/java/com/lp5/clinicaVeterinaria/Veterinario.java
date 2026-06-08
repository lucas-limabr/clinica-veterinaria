package com.lp5.clinicaVeterinaria;

public class Veterinario extends Funcionario implements Subscriber {
    public Veterinario(String nome, String cargo, Funcionario setorSuperior) {
        super(nome, cargo);
        super.responsabilidadeFuncional.add(EmAtendimento.getSituacaoAtendimento());
        super.responsabilidadeFuncional.add(Finalizado.getSituacaoAtendimento());
        super.setorSuperior = setorSuperior;
    }

    @Override
    public String getDescricaoSetor() {
        return "Setor responsável: Veterinário";
    }

    @Override
    public void update(EmAtendimento emAtendimento, Atendimento atendimento) {
    }

    @Override
    public void update(Cancelado cancelado, Atendimento atendimento) {
        this.ultimaNotificacao = "Olá " + this.getNome() + "! O atendimento de número " + atendimento.getId() + " associado ao cliente " + atendimento.getTutor().getNome() + " foi cancelado";
    }

    @Override
    public void update(Finalizado finalizado, Atendimento atendimento) {
    }
}
