package com.lp5.clinicaVeterinaria;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@NoArgsConstructor
@Data
public abstract class Funcionario {
    protected String nome;
    protected String cargo;
    protected String ultimaNotificacao;

    public Funcionario(String nome, String cargo) {
        this.nome = nome;
        this.cargo = cargo;
    }
}
