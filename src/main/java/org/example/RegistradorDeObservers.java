package org.example;

import java.util.List;

public class RegistradorDeObservers {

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
