package org.example;

import java.util.ArrayList;
import java.util.List;

public class Categoria implements Subject {

    private long id;
    private String nome;

    private final List<Observer> observers = new ArrayList<>();

    public long getId() {
        return id;
    }

    public void setId(long id) {
        this.id = id;
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    @Override
    public void registrarObserver(Observer observer) {
        observers.add(observer);
    }

    @Override
    public void removerObserver(Observer observer) {
        observers.remove(observer);
    }

    @Override
    public void notificarObservers(String mensagem) {
        for (Observer observer : observers) {
            observer.receberNotificacao(nome, mensagem);
        }
    }

    public int totalObservers() {
        return observers.size();
    }
}
