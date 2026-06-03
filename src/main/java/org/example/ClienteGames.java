package org.example;

/**
 * Classe ClienteGames — Exemplo de uso da anotação @Observador
 *
 * Esta classe demonstra a evolução da solução com Reflection.
 * Ao anotar a classe com @Observador(categoria = "Games"),
 * o sistema consegue identificar automaticamente, em tempo de
 * execução, que instâncias desta classe devem ser registradas
 * na categoria Games — sem nenhuma configuração manual.
 *
 * Isso reduz o acoplamento: o código principal não precisa saber
 * em qual categoria registrar este tipo de cliente.
 */
@Observador(categoria = "Games")
public class ClienteGames extends Cliente {

    // Herda todo o comportamento de Cliente (Observer)
    // A anotação @Observador indica a categoria de interesse
}
