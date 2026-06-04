package org.example;

import java.util.ArrayList;
import java.util.List;

/*
  Padrão Observer (GoF) — papel: Concrete Observer.
 
  Representa um cliente do sistema. Ao implementar Observer,
  um cliente pode se inscrever em uma ou mais categorias e
  receber notificações automáticas quando promoções forem lançadas.
 
  A lista 'categorias' guarda os nomes das categorias de interesse
  e é usada por RegistradorDeObservers para fazer o vínculo com
  o Subject (Categoria) correspondente.
 */
public class Cliente implements Observer {

    private long id;
    private String nome;
    private String email;

    // Nomes das categorias de interesse declaradas pelo cliente.
    // Usada pelo RegistradorDeObservers para localizar e inscrever
    // este observer no Subject correto.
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

    /** Declara que este cliente tem interesse em uma categoria. */
    public void adicionarCategoria(String nomeCategoria) {
        this.categorias.add(nomeCategoria);
    }

    /**
     * Comportamento concreto do Observer: imprime a notificação no console.
     * Chamado automaticamente por Categoria.notificarObservers quando
     * uma promoção é lançada na categoria em que este cliente está inscrito.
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
