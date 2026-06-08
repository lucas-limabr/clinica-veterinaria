package com.lp5.clinicaVeterinaria;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@NoArgsConstructor
@Data
public class ItemServico {

    private Funcionario funcionario;
    private ServicoVeterinario servicoVeterinario;
    private Animal animal;
    private Atendimento atendimento;

    public ItemServico(Funcionario funcionario, ServicoVeterinario servicoVeterinario, Animal animal, Atendimento atendimento) {
        this.funcionario = funcionario;
        this.servicoVeterinario = servicoVeterinario;
        this.animal = animal;
        this.atendimento = atendimento;
        this.subTotal();
        this.addAnimalListaAtendimento();
        this.definirDescricaoAtendimento();
    }

    private void subTotal() {
        atendimento.setValorTotal(servicoVeterinario.getValorBase());
    }

    private void addAnimalListaAtendimento() {
        this.atendimento.addAnimal(this.animal);
    }

    private void definirDescricaoAtendimento() {
        this.atendimento.setDescricaoServico(atendimento.getDescricaoServico().append(servicoVeterinario.getDescricao()).append(" "));
    }
}
