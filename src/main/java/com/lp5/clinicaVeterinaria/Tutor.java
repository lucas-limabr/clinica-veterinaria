package com.lp5.clinicaVeterinaria;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDate;

@AllArgsConstructor
@NoArgsConstructor
@Data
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
    private String ultimaNotificacao;

    public Tutor(String nome, String telefone, String email, LocalDate dataNascimento, String cpf) {
        this.nome = nome;
        this.telefone = telefone;
        this.email = email;
        this.dataNascimento = dataNascimento;
        this.cpf = cpf;
    }

    @Override
    public void update(EmAtendimento emAtendimento, Atendimento atendimento) {
        this.ultimaNotificacao = "Olá cliente " + this.getNome() + "! O seu atendimento de número " + atendimento.getId() + " foi iniciado";
    }

    @Override
    public void update(Cancelado cancelado, Atendimento atendimento) {
    }

    @Override
    public void update(Finalizado finalizado, Atendimento atendimento) {
    }
}
