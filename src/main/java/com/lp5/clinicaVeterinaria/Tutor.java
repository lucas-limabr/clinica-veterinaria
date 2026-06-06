package com.lp5.clinicaVeterinaria;

import java.time.LocalDate;

public class Tutor implements Subscriber {
    private String nome;
    private String telefone;
    private String email;
    private LocalDate dataNascimento;
    private String cpf;
    private String rua;
    private String numero;
    private String bairro;
    private String complemento;
    private String uf;
    private String cep;

    @Override
    public void update(SituacaoAtendimento context) {

    }
}
