package org.example;

/*
  Modelo de dados que representa uma promoção lançada no sistema.
 
  Não participa diretamente do padrão Observer, é apenas um
  registro histórico criado por SistemaPromocoes.lancarPromocao()
  após a notificação já ter sido disparada pelo Subject.
 */
public class Promocao {

    private long id;

    // Nome da categoria no momento do lançamento (registro histórico).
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
