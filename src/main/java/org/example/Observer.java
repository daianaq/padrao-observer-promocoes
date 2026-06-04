package org.example;

/**
 * Padrão Observer (GoF) — papel: Observer.
 *
 * Contrato que todo observador deve implementar.
 * Qualquer classe interessada em receber notificações de promoções
 * precisa implementar esta interface e fornecer o comportamento
 * concreto de receberNotificacao.
 */
public interface Observer {

    /*
      Chamado automaticamente pelo Subject (Categoria) quando uma
      nova promoção é lançada na categoria em que este observer está inscrito.
     
      @param categoria nome da categoria que originou a notificação
      @param mensagem  texto da promoção
     */
    void receberNotificacao(String categoria, String mensagem);
}
