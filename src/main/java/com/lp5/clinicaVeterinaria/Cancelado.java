package com.lp5.clinicaVeterinaria;

public class Cancelado extends SituacaoAtendimento {
    private static Cancelado cancelado = new Cancelado();

    private Cancelado(){}

    public static Cancelado getSituacaoAtendimento()
    {
        return cancelado;
    }
}
