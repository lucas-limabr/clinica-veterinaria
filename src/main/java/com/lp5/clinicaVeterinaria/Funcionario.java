package com.lp5.clinicaVeterinaria;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@AllArgsConstructor
@NoArgsConstructor
@Data
public class Funcionario implements Subscriber{
    private String nome;
    private String cargo;

    @Override
    public void update(SituacaoAtendimento context) {

    }
}
