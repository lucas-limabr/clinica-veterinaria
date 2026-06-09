package com.lp5.clinicaVeterinaria;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.With;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

@AllArgsConstructor
@Data
public class Atendimento implements Servico, Iterable<Subscriber> {
    private Long id = 0L;
    private StringBuilder descricaoServico = new StringBuilder();
    private BigDecimal valorTotal;
    private IFormaPagamento formaPagamento;
    private SituacaoAtendimento situacaoAtendimento = Agendado.getSituacaoAtendimento();
    private List<Subscriber> subscribers = new ArrayList<>();
    private Tutor tutor;
    private List<Animal> animais = new ArrayList<>();
    private CalculoCommand calculoCommand;

    public Atendimento() {
        this.id++;
    }

    public boolean agendar() {
        return situacaoAtendimento.agendar(this);
    }

    public boolean cancelar() {
        return situacaoAtendimento.cancelar(this);
    }

    public boolean atender() {
        return situacaoAtendimento.atender(this);
    }

    public boolean finalizar() {
        return situacaoAtendimento.finalizar(this);
    }

    public String processarPagamento() {
        return formaPagamento.processarPagamento();
    }

    @Override
    public BigDecimal valorTotal() {
        for (Animal animal : animais) {
            if (animal.isAdotado()) {
                return this.calculoCommand.calcula(this.valorTotal, animal.getDescontoAnimalAdotado());
            }
        }
        return this.valorTotal;
    }

    @Override
    public String getDescricao() {
        return this.descricaoServico.toString();
    }

    public boolean addSubscriber(Subscriber subscriber) {
        return subscribers.add(subscriber);
    }

    public boolean removeSubscriber(Subscriber subscriber) {
        return subscribers.remove(subscriber);
    }

    public boolean addAnimal(Animal animal) {
        return animais.add(animal);
    }

    @Override
    public Iterator<Subscriber> iterator() {
        return subscribers.iterator();
    }
}
