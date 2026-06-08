package com.lp5.clinicaVeterinaria;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;

@NoArgsConstructor
@Data
public class Animal {
    private String nome;
    private String raca;
    private String especie;
    private double peso;
    private double altura;
    private boolean isAdotado;
    private BigDecimal descontoAnimalAdotado = new BigDecimal("10.0");

    public Animal(String nome, String raca, String especie, double peso, double altura, boolean isAdotado) {
        this.nome = nome;
        this.raca = raca;
        this.especie = especie;
        this.peso = peso;
        this.altura = altura;
        this.isAdotado = isAdotado;
    }
}
