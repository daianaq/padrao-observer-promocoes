package org.example;

import java.util.List;

/**
 * Classe RegistradorDeObservers — Evolução com Reflection e Anotações
 *
 * Esta classe representa a evolução da solução.
 * Utiliza a API de Reflection do Java para inspecionar, em tempo de
 * execução, se uma classe possui a anotação @Observador.
 *
 * Se a anotação estiver presente, o cliente é registrado
 * automaticamente na categoria correta, sem que o código principal
 * precise fazer isso manualmente.
 *
 * Benefício: reduz o acoplamento entre o sistema de cadastro
 * e a lógica de registro de observers.
 */
public class RegistradorDeObservers {

    /**
     * Verifica via Reflection se o cliente possui a anotação @Observador.
     * Se sim, registra-o automaticamente nas categorias correspondentes.
     *
     * @param cliente    O cliente a ser analisado
     * @param categorias A lista de categorias disponíveis no sistema
     */
    public static void registrarAutomaticamente(Cliente cliente,
                                                List<Categoria> categorias) {

        Class<?> classe = cliente.getClass();

        // Verifica se a classe possui a anotação @Observador
        if (classe.isAnnotationPresent(Observador.class)) {

            Observador anotacao = classe.getAnnotation(Observador.class);
            String categoriaAlvo = anotacao.categoria();

            // Se a anotação especificar uma categoria, registra nela
            if (!categoriaAlvo.isEmpty()) {

                for (Categoria categoria : categorias) {

                    if (categoria.getNome()
                            .equalsIgnoreCase(categoriaAlvo)) {

                        categoria.registrarObserver(cliente);

                        System.out.println("[Reflection] "
                                + cliente.getNome()
                                + " registrado automaticamente em: "
                                + categoria.getNome());
                    }
                }
            }
        }
    }

    /**
     * Registra manualmente o cliente nas categorias que ele selecionou
     * durante o cadastro (fluxo padrão sem anotação).
     *
     * @param cliente    O cliente a ser registrado
     * @param categorias A lista de categorias disponíveis no sistema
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
}
