package org.example;

/*
 Padrão Observer (GoF) — papel: Subject.
 
  Contrato que todo objeto publicador deve implementar.
  Define as três operações canônicas do Subject:
  registrar, remover e notificar observers.
  Programar para esta interface (em vez de Categoria diretamente)
  isola o código cliente das implementações concretas.
 */
public interface Subject {

    // Inscreve um observer para receber notificações futuras.
    void registrarObserver(Observer observer);

    // Remove a inscrição de um observer; ele deixa de receber notificações.
    void removerObserver(Observer observer);

    // Percorre todos os observers inscritos e chama receberNotificacao em cada um.
    // @param mensagem texto da promoção a ser distribuída
    void notificarObservers(String mensagem);
}
