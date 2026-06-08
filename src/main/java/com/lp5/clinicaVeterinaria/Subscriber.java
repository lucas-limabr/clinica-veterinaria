package com.lp5.clinicaVeterinaria;

public interface Subscriber {
    void update(EmAtendimento emAtendimento, Atendimento atendimento);
    void update(Cancelado cancelado, Atendimento atendimento);
    void update(Finalizado finalizado, Atendimento atendimento);
}
