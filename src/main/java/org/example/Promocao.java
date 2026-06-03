package org.example;

/**
 * Classe Promocao — Modelo de dados
 *
 * Representa uma promoção associada a uma categoria.
 * Quando criada, aciona a notificação no Subject (Categoria).
 */
public class Promocao {

    private long id;
    private String categoria;
    private String mensagem;

    public long getId() {
        return id;
    }

    public void setId(long id) {
        this.id = id;
    }

    public String getCategoria() {
        return categoria;
    }

    public void setCategoria(String categoria) {
        this.categoria = categoria;
    }

    public String getMensagem() {
        return mensagem;
    }

    public void setMensagem(String mensagem) {
        this.mensagem = mensagem;
    }
}
