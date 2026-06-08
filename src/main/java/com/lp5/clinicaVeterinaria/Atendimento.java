package com.lp5.clinicaVeterinaria;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;

@AllArgsConstructor
@Data
public class Atendimento implements Servico {
    private Long id = 0L;
    private StringBuilder descricaoServico = new StringBuilder();
    private BigDecimal valorTotal;
    private IFormaPagamento formaPagamento;
    private List<SubscriberEmAtendimento> subscribersEmAtendimento = new ArrayList<>();
    private List<SubscriberAtendCancelado> subscribersAtendCancelado = new ArrayList<>();
    private List<SubscriberAtendFinalizado> subscribersAtendFinalizado = new ArrayList<>();
    private SituacaoAtendimento situacaoAtendimento = Agendado.getSituacaoAtendimento();
    private Tutor tutor;
    private List<Animal> animais = new ArrayList<>();

    public Atendimento() {
        this.id++;
    }

    public boolean agendar() {
        return situacaoAtendimento.agendar(this);
    }

    public boolean cancelar() {
        if (situacaoAtendimento.cancelar(this)) {
            for (SubscriberAtendCancelado item : subscribersAtendCancelado) {
                item.updateAtendCancelado(this);
            }
            return true;
        }
        return false;
    }

    public boolean atender() {
        if (situacaoAtendimento.atender(this)) {
            for (SubscriberEmAtendimento item : subscribersEmAtendimento) {
                item.updateEmAtendimento(this);
            }
            return true;
        }
        return false;
    }

    public boolean finalizar() {
        if (situacaoAtendimento.finalizar(this)) {
            for (SubscriberAtendFinalizado item : subscribersAtendFinalizado) {
                item.updateAtendFinalizado(this);
            }
            return true;
        }
        return false;
    }

    public String processarPagamento() {
        return formaPagamento.processarPagamento();
    }

    @Override
    public BigDecimal valorTotal() {
        for (Animal animal : animais) {
            if (animal.isAdotado()) {
                return this.valorTotal.subtract(animal.getDescontoAnimalAdotado());
            }
        }
        return this.valorTotal;
    }

    @Override
    public String getDescricao() {
        return this.descricaoServico.toString();
    }

    public boolean addSubscriberEmAtendimento(SubscriberEmAtendimento subscriber) {
        return subscribersEmAtendimento.add(subscriber);
    }

    public boolean removeSubscriberEmAtendimento(SubscriberEmAtendimento subscriber) {
        return subscribersEmAtendimento.remove(subscriber);
    }

    public boolean addSubscriberAtendCancelado(SubscriberAtendCancelado subscriber) {
        return subscribersAtendCancelado.add(subscriber);
    }

    public boolean removeSubscriberAtendCancelado(SubscriberAtendCancelado subscriber) {
        return subscribersAtendCancelado.remove(subscriber);
    }

    public boolean addSubscriberAtendFinalizado(SubscriberAtendFinalizado subscriber) {
        return subscribersAtendFinalizado.add(subscriber);
    }

    public boolean removeSubscriberAtendFinalizado(SubscriberAtendFinalizado subscriber) {
        return subscribersAtendFinalizado.remove(subscriber);
    }

    public boolean addAnimal(Animal animal) {
        return animais.add(animal);
    }
}
