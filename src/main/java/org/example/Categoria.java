package org.example;

import java.util.ArrayList;
import java.util.List;

/**
 * Classe Categoria — Concrete Subject (Padrão GoF - Observer)
 *
 * Antes: Categoria era apenas um modelo de dados (id + nome).
 * Agora: Categoria implementa Subject e gerencia a lista de
 *        Observers inscritos nela.
 *
 * Quando uma promoção é lançada em uma categoria, ela notifica
 * apenas os clientes registrados naquela categoria.
 */
public class Categoria implements Subject {

    private long id;
    private String nome;

    // Lista de observers inscritos nesta categoria
    private final List<Observer> observers = new ArrayList<>();

    // --- Getters e Setters ---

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

    // --- Implementação do Subject ---

    /**
     * Registra um Observer (cliente) nesta categoria.
     * A partir deste momento, ele receberá as notificações.
     */
    @Override
    public void registrarObserver(Observer observer) {
        observers.add(observer);
    }

    /**
     * Remove um Observer (cliente) desta categoria.
     * Ele deixa de receber notificações.
     */
    @Override
    public void removerObserver(Observer observer) {
        observers.remove(observer);
    }

    /**
     * Percorre a lista de observers e notifica cada um deles.
     * Somente quem está inscrito recebe a mensagem.
     */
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
