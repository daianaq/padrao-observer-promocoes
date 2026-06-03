package org.example;

/**
 * Interface Subject (Padrão GoF - Observer)
 *
 * Define o contrato para os objetos que geram eventos (publicadores).
 * O Subject mantém a lista de Observers e os notifica quando
 * algo relevante acontece.
 */
public interface Subject {

    void registrarObserver(Observer observer);

    void removerObserver(Observer observer);

    void notificarObservers(String mensagem);
}
