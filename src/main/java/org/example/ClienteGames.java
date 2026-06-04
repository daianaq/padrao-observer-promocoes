package org.example;

/*
  V2 — Concrete Observer anotado, usado para demonstrar Reflection.
 
  Herda todo o comportamento de Cliente (incluindo receberNotificacao).
  A diferença em relação a um Cliente comum está na annotation:
  @Observador(categoria = "Games") declara o interesse diretamente
  no tipo, sem necessidade de chamadas manuais a adicionarCategoria().
 
  Quando RegistradorDeObservers.registrarAutomaticamente() recebe
  um objeto desta classe, ele usa Reflection para:
    1. Detectar que @Observador está presente
    2. Ler o valor "Games" do atributo categoria
    3. Localizar a Categoria correspondente
   4. Chamar registrarObserver — tudo sem configuração externa
 */
@Observador(categoria = "Games")
public class ClienteGames extends Cliente {
    // Corpo intencionalmente vazio: toda a lógica vem de Cliente.
    // O único elemento novo é a annotation acima.
}
