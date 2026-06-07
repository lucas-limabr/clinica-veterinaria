package com.lp5.clinicaVeterinaria;

import java.time.LocalDate;

public class BuilderTutor {
    private Tutor tutor;

    public BuilderTutor() {
        tutor = new Tutor();
    }

    public Tutor build() {
        if (tutor.getNome() == null) {
            throw new IllegalArgumentException("O campo nome é obrigatório");
        }
        if (tutor.getCpf() == null) {
            throw new IllegalArgumentException("O campo cpf é obrigatório");
        }
        return tutor;
    }

    public BuilderTutor setNome(String nome) {
        tutor.setNome(nome);
        return this;
    }

    public BuilderTutor setTelefone(String telefone) {
        tutor.setTelefone(telefone);
        return this;
    }

    public BuilderTutor setEmail(String email) {
        tutor.setEmail(email);
        return this;
    }

    public BuilderTutor setDataNascimento(LocalDate dataNascimento) {
        tutor.setDataNascimento(dataNascimento);
        return this;
    }

    public BuilderTutor setCpf(String cpf) {
        tutor.setCpf(cpf);
        return this;
    }

    public BuilderTutor setRua(String rua) {
        tutor.setRua(rua);
        return this;
    }

    public BuilderTutor setNumero(String numero) {
        tutor.setNumero(numero);
        return this;
    }

    public BuilderTutor setCep(String cep) {
        tutor.setCep(cep);
        return this;
    }

    public BuilderTutor setBairro(String bairro) {
        tutor.setBairro(bairro);
        return this;
    }

    public BuilderTutor setComplemento(String complemento) {
        tutor.setComplemento(complemento);
        return this;
    }

    public BuilderTutor setUf(String uf) {
        tutor.setUf(uf);
        return this;
    }
}
