package org.example;

import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;

/* V2 — Annotation customizada do padrão Observer com Reflection.
 
  Aplicada a classes que implementam Observer para declarar
  estaticamente em qual categoria elas têm interesse.
 
  Isso elimina a necessidade de configuração manual:
  em vez de chamar adicionarCategoria() + registrarPorInteresse(),
  basta anotar a classe e chamar registrarAutomaticamente().
 
  @Retention(RUNTIME)  — mantida no bytecode para que Reflection
                         possa lê-la em tempo de execução via
                         isAnnotationPresent / getAnnotation.
  @Target(TYPE)         — aplicável apenas a classes (tipos),
                         não a métodos ou campos.
 */
@Retention(RetentionPolicy.RUNTIME)
@Target(ElementType.TYPE)
public @interface Observador {

    /*
      Nome da categoria de interesse do observer anotado.
      Deve corresponder (case-insensitive) ao nome de uma Categoria
      existente na lista do sistema.
     */
    String categoria();
}
