package org.example;

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

/*
  Ponto de entrada e coordenador do sistema.
 
  Gerencia o ciclo de vida dos objetos (clientes, categorias, promoções)
  e orquestra as interações entre eles via menu interativo no console.
 
  Não conhece os detalhes de como a notificação é entregue —
  apenas delega para Categoria.notificarObservers(), deixando o
  padrão Observer cuidar da distribuição.
 */
public class SistemaPromocoes {

    // Contadores auto-incrementais para gerar IDs únicos
    static long proximoClienteId = 1;
    static long proximaCategoriaId = 1;
    static long proximaPromocaoId = 1;

    // Listas em memória que funcionam como repositório do sistema
    static final List<Cliente> clientes = new ArrayList<>();
    static final List<Categoria> categorias = new ArrayList<>();
    static final List<Promocao> promocoes = new ArrayList<>();

    static final Scanner sc = new Scanner(System.in);

    public static void main(String[] args) {

        carregarDadosIniciais();

        while (true) {

            System.out.println("\n=== SISTEMA DE PROMOÇÕES ===");
            System.out.println("1 - Cadastrar cliente");
            System.out.println("2 - Cadastrar categoria");
            System.out.println("3 - Lançar promoção");
            System.out.println("4 - Listar clientes");
            System.out.println("5 - Listar promoções");
            System.out.println("6 - Cancelar inscrição de cliente");
            System.out.println("7 - Demonstrar Reflection + Annotation");
            System.out.println("0 - Sair");
            System.out.print("> ");

            switch (sc.nextLine()) {

                case "1" -> cadastrarCliente();
                case "2" -> cadastrarCategoria();
                case "3" -> lancarPromocao();
                case "4" -> listarClientes();
                case "5" -> listarPromocoes();
                case "6" -> cancelarInscricao();
                case "7" -> demonstrarReflection();
                case "0" -> {
                    System.out.println("Sistema encerrado.");
                    return;
                }
                default -> System.out.println("Opção inválida.");
            }
        }
    }

    // Cria um novo cliente, vincula seus interesses e o inscreve nas categorias via V1. 
    static void cadastrarCliente() {

        System.out.print("Nome: ");
        String nome = sc.nextLine();

        System.out.print("Email: ");
        String email = sc.nextLine();

        Cliente cliente = new Cliente();
        cliente.setId(proximoClienteId++);
        cliente.setNome(nome);
        cliente.setEmail(email);

        if (!categorias.isEmpty()) {

            System.out.println("\n=== CATEGORIAS DISPONÍVEIS ===");

            for (Categoria categoria : categorias) {
                System.out.println(categoria.getId()
                        + " - " + categoria.getNome());
            }

            System.out.println("Digite os IDs das categorias de interesse");
            System.out.println("(separados por vírgula, ex: 1,2) ou Enter para pular:");
            System.out.print("> ");

            String entrada = sc.nextLine().trim();

            if (!entrada.isEmpty()) {

                String[] ids = entrada.split(",");

                for (String idStr : ids) {

                    try {
                        long catId = Long.parseLong(idStr.trim());
                        Categoria categoria = buscarCategoria(catId);

                        if (categoria != null) {
                            cliente.adicionarCategoria(categoria.getNome());
                        }

                    } catch (NumberFormatException e) {
                        System.out.println("ID inválido ignorado: " + idStr);
                    }
                }
            }
        }

        clientes.add(cliente);

        // V1: vincula o cliente como observer nas categorias de interesse (registro manual)
        RegistradorDeObservers.registrarPorInteresse(cliente, categorias);

        System.out.println("Cliente cadastrado com sucesso.");

        if (!cliente.getCategorias().isEmpty()) {
            System.out.println("Inscrito em: " + cliente.getCategorias());
        }
    }

    // Cria uma nova Categoria (Subject) e a adiciona ao sistema. 
    static void cadastrarCategoria() {

        System.out.print("Nome da categoria: ");
        String nome = sc.nextLine();

        Categoria categoria = new Categoria();
        categoria.setId(proximaCategoriaId++);
        categoria.setNome(nome);

        categorias.add(categoria);

        System.out.println("Categoria cadastrada.");
    }

    /*
      Lança uma promoção em uma categoria e dispara o padrão Observer.
     
      Fluxo:
        1. Usuário escolhe a categoria e digita a mensagem
        2. Um objeto Promoção é criado como registro histórico
        3. categoria.notificarObservers() é chamado — ponto central do Observer
       4. Cada Observer inscrito recebe a notificação automaticamente
     */
    static void lancarPromocao() {

        if (categorias.isEmpty()) {
            System.out.println("Nenhuma categoria cadastrada.");
            return;
        }

        System.out.println("\n=== CATEGORIAS ===");

        for (Categoria categoria : categorias) {
            System.out.println(categoria.getId()
                    + " - " + categoria.getNome()
                    + " (" + categoria.totalObservers()
                    + " inscritos)");
        }

        System.out.print("Categoria da promoção: ");
        long categoriaId = Long.parseLong(sc.nextLine());

        Categoria categoria = buscarCategoria(categoriaId);

        if (categoria == null) {
            System.out.println("Categoria não encontrada.");
            return;
        }

        System.out.print("Mensagem da promoção: ");
        String message = sc.nextLine();

        Promocao promocao = new Promocao();
        promocao.setId(proximaPromocaoId++);
        promocao.setCategoria(categoria.getNome());
        promocao.setMensagem(message);

        promocoes.add(promocao);

        System.out.println("\n>>> Notificando observers da categoria: "
                + categoria.getNome());

        // Núcleo do padrão Observer: Subject notifica todos os inscritos
        categoria.notificarObservers(message);

        System.out.println("\nTotal de notificações enviadas: "
                + categoria.totalObservers());
    }

    // Remove um cliente de uma categoria: chama removerObserver no Subject.
    static void cancelarInscricao() {

        if (clientes.isEmpty()) {
            System.out.println("Nenhum cliente cadastrado.");
            return;
        }

        listarClientes();

        System.out.print("\nID do cliente: ");
        long clienteId = Long.parseLong(sc.nextLine());

        Cliente cliente = buscarCliente(clienteId);

        if (cliente == null) {
            System.out.println("Cliente não encontrado.");
            return;
        }

        System.out.println("\n=== CATEGORIAS ===");

        for (Categoria categoria : categorias) {
            System.out.println(categoria.getId()
                    + " - " + categoria.getNome());
        }

        System.out.print("ID da categoria para cancelar inscrição: ");
        long catId = Long.parseLong(sc.nextLine());

        Categoria categoria = buscarCategoria(catId);

        if (categoria == null) {
            System.out.println("Categoria não encontrada.");
            return;
        }

        // Desinscreve o observer do Subject e atualiza a lista de interesses do cliente
        categoria.removerObserver(cliente);
        cliente.getCategorias().remove(categoria.getNome());

        System.out.println(cliente.getNome()
                + " removido da categoria " + categoria.getNome());
    }

    // Exibe todos os clientes cadastrados com seus interesses. 
    static void listarClientes() {

        System.out.println("\n=== CLIENTES ===");

        if (clientes.isEmpty()) {
            System.out.println("Nenhum cliente cadastrado.");
            return;
        }

        for (Cliente cliente : clientes) {

            System.out.println(cliente.getId()
                    + " - " + cliente.getNome());
            System.out.println("  Email: " + cliente.getEmail());

            if (cliente.getCategorias().isEmpty()) {
                System.out.println("  Interesses: nenhum");
            } else {
                System.out.println("  Interesses: " + cliente.getCategorias());
            }
        }
    }

    // Exibe o histórico de promoções lançadas.
    static void listarPromocoes() {

        System.out.println("\n=== PROMOÇÕES ===");

        if (promocoes.isEmpty()) {
            System.out.println("Nenhuma promoção cadastrada.");
            return;
        }

        for (Promocao promocao : promocoes) {
            System.out.println(promocao.getId()
                    + " - [" + promocao.getCategoria() + "]");
            System.out.println("  " + promocao.getMensagem());
        }
    }

    // Busca um cliente pelo ID; retorna null se não encontrado. 
    static Cliente buscarCliente(long id) {

        for (Cliente cliente : clientes) {
            if (cliente.getId() == id) {
                return cliente;
            }
        }
        return null;
    }

    // Busca uma categoria pelo ID; retorna null se não encontrada.
    static Categoria buscarCategoria(long id) {

        for (Categoria categoria : categorias) {
            if (categoria.getId() == id) {
                return categoria;
            }
        }
        return null;
    }

    /*
      Popula o sistema com dados de exemplo para facilitar a demonstração.
      Cria 3 categorias (Games, Livros, Eletrônicos) e 3 clientes com
      diferentes combinações de interesse, inscrevendo cada um via V1.
     */
    static void carregarDadosIniciais() {

        Categoria games = new Categoria();
        games.setId(proximaCategoriaId++);
        games.setNome("Games");
        categorias.add(games);

        Categoria livros = new Categoria();
        livros.setId(proximaCategoriaId++);
        livros.setNome("Livros");
        categorias.add(livros);

        Categoria eletronicos = new Categoria();
        eletronicos.setId(proximaCategoriaId++);
        eletronicos.setNome("Eletrônicos");
        categorias.add(eletronicos);

        Cliente ana = new Cliente();
        ana.setId(proximoClienteId++);
        ana.setNome("Ana Silva");
        ana.setEmail("anaSilva@email.com");
        ana.adicionarCategoria("Games");
        clientes.add(ana);
        RegistradorDeObservers.registrarPorInteresse(ana, categorias);

        Cliente joao = new Cliente();
        joao.setId(proximoClienteId++);
        joao.setNome("João Santos");
        joao.setEmail("joao@email.com");
        joao.adicionarCategoria("Livros");
        joao.adicionarCategoria("Eletrônicos");
        clientes.add(joao);
        RegistradorDeObservers.registrarPorInteresse(joao, categorias);

        Cliente maria = new Cliente();
        maria.setId(proximoClienteId++);
        maria.setNome("Maria Oliveira");
        maria.setEmail("maria@email.com");
        maria.adicionarCategoria("Games");
        maria.adicionarCategoria("Livros");
        maria.adicionarCategoria("Eletrônicos");
        clientes.add(maria);
        RegistradorDeObservers.registrarPorInteresse(maria, categorias);

        System.out.println("Dados iniciais carregados.");
        System.out.println("Clientes: Ana (Games), João (Livros + Eletrônicos), Maria (todos)");
    }

    /**
     * V2 — Demonstra o registro automático via Reflection e Annotation.
     *
     * Cria um ClienteGames (anotado com @Observador), imprime
     * as informações obtidas via Reflection e chama
     * registrarAutomaticamente para inscrever o observer sem
     * nenhuma configuração manual. Em seguida dispara uma promoção
     * de teste para confirmar que o observer recebe a notificação.
     */
    static void demonstrarReflection() {

        System.out.println("\n=== DEMONSTRAÇÃO: REFLECTION + ANNOTATION ===");
        System.out.println("Criando ClienteGames anotado com @Observador(categoria=\"Games\")...");

        ClienteGames clienteGames = new ClienteGames();
        clienteGames.setId(proximoClienteId++);
        clienteGames.setNome("Gamer via Reflection");
        clienteGames.setEmail("gamer@email.com");

        // Reflection: inspeciona a classe em tempo de execução
        Class<?> classe = clienteGames.getClass();
        System.out.println("\n[Reflection] Classe inspecionada: " + classe.getSimpleName());

        boolean possuiAnotacao = classe.isAnnotationPresent(Observador.class);
        System.out.println("[Reflection] isAnnotationPresent(@Observador): " + possuiAnotacao);

        if (possuiAnotacao) {
            Observador anotacao = classe.getAnnotation(Observador.class);
            System.out.println("[Reflection] getAnnotation -> categoria: \"" + anotacao.categoria() + "\"");
        }

        System.out.println("\nRegistrando via registrarAutomaticamente (sem configuração manual)...");
        RegistradorDeObservers.registrarAutomaticamente(clienteGames, categorias);

        for (Categoria c : categorias) {
            if (c.getNome().equalsIgnoreCase("Games")) {
                System.out.println("Observers em '" + c.getNome() + "' após registro: " + c.totalObservers());
                System.out.println("\nDisparando promoção de teste:");
                c.notificarObservers("40% OFF em jogos! (observer registrado via Reflection)");
                break;
            }
        }
    }
}
