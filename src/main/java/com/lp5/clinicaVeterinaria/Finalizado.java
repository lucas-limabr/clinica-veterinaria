package com.lp5.clinicaVeterinaria;

public class Finalizado extends SituacaoAtendimento{
    private static Finalizado finalizado = new Finalizado();

    private Finalizado(){}

    public static Finalizado getSituacaoAtendimento()
    {
        return finalizado;
    }
}
