package org.example;

import java.util.ArrayList;
import java.util.List;

public class Cliente implements Observer {

    private long id;
    private String nome;
    private String email;

    private final List<String> categorias = new ArrayList<>();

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

    @Override
    public void receberNotificacao(String categoria, String mensagem) {

        System.out.println("\n---------------------");
        System.out.println("Notificação enviada para: " + nome);
        System.out.println("Email: " + email);
        System.out.println("Categoria: " + categoria);
        System.out.println("Mensagem: " + mensagem);
    }
}
