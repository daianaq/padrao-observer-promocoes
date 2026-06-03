package org.example;

import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;

/**
 * Anotação personalizada: @Observador
 *
 * Evolução da solução usando Reflection e Anotações.
 *
 * Marca uma classe como observadora do sistema de promoções.
 * Utilizada em conjunto com Reflection para registrar
 * observadores automaticamente, sem necessidade de
 * configuração manual no código.
 *
 * @Retention(RUNTIME) → a anotação fica disponível em tempo de execução,
 *                        permitindo que Reflection a enxergue.
 * @Target(TYPE)        → pode ser aplicada apenas em classes.
 */
@Retention(RetentionPolicy.RUNTIME)
@Target(ElementType.TYPE)
public @interface Observador {

    String categoria() default "";
}
