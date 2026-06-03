package org.example;

import java.util.ArrayList;
import java.util.List;

/**
 * Classe Cliente — Concrete Observer (Padrão GoF - Observer)
 *
 * Antes: Cliente era apenas um modelo de dados (sem comportamento).
 * Agora: Cliente implementa Observer e pode receber notificações
 *        das categorias em que está inscrito.
 *
 * O cliente também mantém uma lista de categorias de interesse,
 * usada para controlar em quais Subjects ele se registra.
 */
public class Cliente implements Observer {

    private long id;
    private String nome;
    private String email;

    // Categorias de interesse do cliente
    private final List<String> categorias = new ArrayList<>();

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

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public List<String> getCategorias() {
        return categorias;
    }

    public void adicionarCategoria(String nomeCategoria) {
        this.categorias.add(nomeCategoria);
    }

    // --- Implementação do Observer ---

    /**
     * Método chamado automaticamente pelo Subject (Categoria)
     * quando uma nova promoção é lançada.
     *
     * Somente clientes inscritos na categoria recebem a notificação.
     */
    @Override
    public void receberNotificacao(String categoria, String mensagem) {

        System.out.println("\n---------------------");
        System.out.println("Notificação enviada para: " + nome);
        System.out.println("Email: " + email);
        System.out.println("Categoria: " + categoria);
        System.out.println("Mensagem: " + mensagem);
    }
}
