package org.example;

import java.util.List;

/*
  Utilitário responsável por vincular Observers às Categorias (Subjects).
 
  Concentra as duas estratégias de registro disponíveis no sistema:
    - V1: registro manual por interesse declarado explicitamente
    - V2: registro automático via Reflection lendo @Observador
 
  Manter os dois métodos evidencia a evolução da solução:
  registrarPorInteresse representa o estado anterior (V1) e
  registrarAutomaticamente representa a melhoria introduzida (V2).
 */
public class RegistradorDeObservers {

    /*
     V1 — Registro manual.
     
      Percorre a lista de categorias de interesse do cliente e,
      para cada correspondência encontrada (case-insensitive),
      inscreve o cliente no Subject (Categoria) correto.
     
      Requer que o chamador já tenha configurado as categorias
      no cliente via adicionarCategoria() antes de chamar este método.
     
      @param cliente    observer a ser inscrito
      @param categorias lista de Subjects disponíveis no sistema
     */
    public static void registrarPorInteresse(Cliente cliente,
                                             List<Categoria> categorias) {

        for (String interesse : cliente.getCategorias()) {

            for (Categoria categoria : categorias) {

                if (categoria.getNome()
                        .equalsIgnoreCase(interesse)) {

                    categoria.registrarObserver(cliente);
                }
            }
        }
    }

    public static void registrarAutomaticamente(Observer observer,
                                                List<Categoria> categorias) {

        // Obtém o objeto Class que representa o tipo real do observer em runtime
        Class<?> classe = observer.getClass();

        // Verifica via Reflection se a annotation @Observador está presente na classe
        if (classe.isAnnotationPresent(Observador.class)) {

            // Lê os dados da annotation sem precisar conhecer o tipo concreto
            Observador anotacao = classe.getAnnotation(Observador.class);
            String categoriaInteresse = anotacao.categoria();

            // Localiza a Categoria correspondente e inscreve o observer
            for (Categoria categoria : categorias) {

                if (categoria.getNome().equalsIgnoreCase(categoriaInteresse)) {
                    categoria.registrarObserver(observer);
                }
            }
        }
    }
}
