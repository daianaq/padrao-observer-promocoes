package org.example;

/**
 * Interface Observer (Padrão GoF - Observer)
 *
 * Define o contrato que todos os observadores devem implementar.
 * Qualquer objeto que queira ser notificado sobre promoções
 * precisa implementar este método.
 */
public interface Observer {

    void receberNotificacao(String categoria, String mensagem);
}
