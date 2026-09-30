# Sistema de Promoções — Padrão Observer

## 📝 Sobre o projeto

Projeto desenvolvido para estudar e aplicar o **padrão de projeto Observer (GoF)** em Java.

O sistema simula uma plataforma de promoções em que clientes podem se cadastrar em categorias de interesse e receber notificações apenas quando uma nova promoção é publicada em uma categoria que acompanham.

O projeto foi desenvolvido de forma incremental, utilizando branches para representar a evolução da implementação.

## 🎯 Objetivo

Praticar conceitos de:

* Programação Orientada a Objetos (POO)
* Padrões de projeto
* Interfaces
* Baixo acoplamento
* Notificações entre objetos
* Anotações personalizadas

## 🔄 Evolução do projeto

### V0 — Sistema inicial

Na primeira versão, o sistema possuía uma implementação simples de promoções.

Quando uma nova promoção era cadastrada, ela era enviada para **todos os clientes**, independentemente de suas categorias de interesse.

Essa versão serviu como ponto de partida para identificar o problema que seria resolvido com o padrão Observer.

### V1 — Implementação do Observer

Na segunda versão, foi implementado o **padrão Observer**.

Foram criadas as interfaces:

* `Subject`
* `Observer`

E a classe:

* `RegistradorDeObservers`

A classe `Categoria` passou a atuar como **Subject**, enquanto `Cliente` atua como **Observer**.

Agora, os clientes podem se inscrever em categorias específicas e recebem notificações somente quando uma promoção é publicada em uma categoria de seu interesse.

Também foi implementada a possibilidade de cancelar a inscrição em uma categoria.

### V2 — Anotação e Reflection

Na terceira versão, foi adicionada uma forma automática de registrar observers utilizando **anotações personalizadas e Reflection**.

Foi criada a anotação:

```java
@Observador(categoria = "Games")
```

Com isso, um cliente pode indicar diretamente em sua classe qual categoria deseja observar.

O `RegistradorDeObservers` utiliza Reflection para identificar a anotação e realizar o registro automaticamente.

A implementação manual da V1 também foi mantida para demonstrar as duas abordagens.

## 🏗️ Estrutura principal

```text
src/
└── main/
    └── java/
        └── org/
            └── example/
                ├── Categoria.java
                ├── Cliente.java
                ├── ClienteGames.java
                ├── Promocao.java
                ├── SistemaPromocoes.java
                ├── Observer.java
                ├── Subject.java
                ├── RegistradorDeObservers.java
                └── Observador.java
```

## 📌 Principais classes

### `Categoria`

Representa uma categoria de promoções e atua como **Subject** no padrão Observer.

É responsável por:

* Cadastrar observers
* Remover observers
* Notificar observers sobre novas promoções

### `Cliente`

Representa um cliente que pode acompanhar diferentes categorias.

Atua como **Observer** e recebe as notificações das categorias nas quais está inscrito.

### `Promocao`

Representa uma promoção cadastrada no sistema.

### `Observer`

Interface que define o comportamento esperado dos objetos que receberão notificações.

### `Subject`

Interface que define as operações relacionadas ao gerenciamento dos observers.

### `RegistradorDeObservers`

Centraliza o processo de registro dos observers nas categorias.

Na V2, também utiliza **Reflection** para realizar registros automaticamente a partir da anotação `@Observador`.

### `ClienteGames`

Exemplo de implementação automática de um observer utilizando a anotação:

```java
@Observador(categoria = "Games")
```

### `Observador`

Anotação personalizada utilizada para indicar a categoria que um observer deve acompanhar.

## 🧠 Padrão Observer

O padrão Observer permite criar uma relação de **um para muitos** entre objetos.

## 📚 Conceitos praticados

Durante o desenvolvimento foram praticados conceitos como:

* Encapsulamento
* Herança
* Interfaces
* Polimorfismo
* Composição
* Padrão Observer
* Separação de responsabilidades
* Baixo acoplamento
* Anotações personalizadas
* Reflection
* Evolução incremental do código
