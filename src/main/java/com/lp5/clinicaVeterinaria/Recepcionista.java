package com.lp5.clinicaVeterinaria;

public class Recepcionista extends Funcionario implements SubscriberAtendFinalizado {

    public Recepcionista(String nome, String cargo, Funcionario setorSuperior) {
        super(nome, cargo);
        super.responsabilidadeFuncional.add(Agendado.getSituacaoAtendimento());
        super.responsabilidadeFuncional.add(Cancelado.getSituacaoAtendimento());
        super.setorSuperior = setorSuperior;
    }

    @Override
    public String getDescricaoSetor() {
        return "Setor responsável: Recepção";
    }

    @Override
    public void updateAtendFinalizado(Atendimento atendimento) {
        this.ultimaNotificacao = "Olá " + this.getNome() + "! O atendimento de número " + atendimento.getId() + " associado ao cliente " + atendimento.getTutor().getNome() + " foi finalizado";
    }
}
