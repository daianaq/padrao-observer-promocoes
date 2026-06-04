package org.example;

import java.util.ArrayList;
import java.util.List;

/*
  Padrão Observer (GoF) — papel: Concrete Subject.
 
  Representa uma categoria de produtos (ex.: Games, Livros, Eletrônicos).
  Mantém a lista de observers inscritos e é responsável por notificá-los
  sempre que uma promoção for lançada nesta categoria.
 
  Ao implementar Subject, Categoria fica desacoplada dos tipos concretos
  de observers, ela conhece apenas a interface Observer.
 */
public class Categoria implements Subject {

    private long id;
    private String nome;

    // Lista de observers inscritos nesta categoria.
    // Tipada como Observer (interface) para aceitar qualquer implementação.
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

    // Inscreve o observer na categoria; ele passará a receber notificações. 
    @Override
    public void registrarObserver(Observer observer) {
        observers.add(observer);
    }

    // Remove o observer da lista; ele deixa de receber notificações. 
    @Override
    public void removerObserver(Observer observer) {
        observers.remove(observer);
    }

    /*
      Itera sobre todos os observers inscritos e entrega a mensagem.
      Este é o núcleo do padrão Observer: o Subject não sabe quem são
      os observers nem o que eles fazem com a notificação.
     */
    @Override
    public void notificarObservers(String mensagem) {
        for (Observer observer : observers) {
            observer.receberNotificacao(nome, mensagem);
        }
    }

    // Retorna a quantidade de observers atualmente inscritos.
    public int totalObservers() {
        return observers.size();
    }
}
