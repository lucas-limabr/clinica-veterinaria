package com.lp5.clinicaVeterinaria;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.ArrayList;
import java.util.List;

@NoArgsConstructor
@Data
public abstract class Funcionario {
    protected String nome;
    protected String cargo;
    protected String ultimaNotificacao;
    protected List<SituacaoAtendimento> responsabilidadeFuncional = new ArrayList<>();
    protected Funcionario setorSuperior;

    public Funcionario(String nome, String cargo) {
        this.nome = nome;
        this.cargo = cargo;
    }

    public abstract String getDescricaoSetor();

    public String responsavelEtapaAtendimento(Atendimento atendimento) {
        if (responsabilidadeFuncional.contains(atendimento.getSituacaoAtendimento())) {
            return getDescricaoSetor();
        } else {
            if (setorSuperior != null) {
                return setorSuperior.responsavelEtapaAtendimento(atendimento);
            } else {
                return "Não foi possível realizar o atendimento";
            }
        }
    }
}
