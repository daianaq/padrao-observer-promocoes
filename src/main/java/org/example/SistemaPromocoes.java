package org.example;

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

/*
 * V1 — Padrão de Projeto Observer aplicado
 *
 * Solução:
 * Cada Categoria atua como Subject (publicador).
 * Cada Cliente atua como Observer (assinante).
 * Um cliente só recebe promoções das categorias em que está inscrito.
 *
 * Evolução:
 * A classe RegistradorDeObservers usa Reflection e a anotação
 * @Observador para registrar observadores automaticamente,
 * reduzindo o acoplamento entre as classes.
 */
public class SistemaPromocoes {

    static long proximoClienteId = 1;
    static long proximaCategoriaId = 1;
    static long proximaPromocaoId = 1;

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
            System.out.println("7 - Demonstrar Reflection (@Observador)");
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

    // --- CADASTRO DE CLIENTE ---
    static void cadastrarCliente() {

        System.out.print("Nome: ");
        String nome = sc.nextLine();

        System.out.print("Email: ");
        String email = sc.nextLine();

        Cliente cliente = new Cliente();
        cliente.setId(proximoClienteId++);
        cliente.setNome(nome);
        cliente.setEmail(email);

        // Mostra categorias disponíveis para o cliente escolher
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

        // Registra o cliente como Observer nas categorias de interesse
        RegistradorDeObservers.registrarPorInteresse(cliente, categorias);

        System.out.println("Cliente cadastrado com sucesso.");

        if (!cliente.getCategorias().isEmpty()) {
            System.out.println("Inscrito em: " + cliente.getCategorias());
        }
    }

    // --- CADASTRO DE CATEGORIA ---
    static void cadastrarCategoria() {

        System.out.print("Nome da categoria: ");
        String nome = sc.nextLine();

        Categoria categoria = new Categoria();
        categoria.setId(proximaCategoriaId++);
        categoria.setNome(nome);

        categorias.add(categoria);

        System.out.println("Categoria cadastrada.");
    }

    // --- LANÇAR PROMOÇÃO (agora com Observer) ---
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
        String mensagem = sc.nextLine();

        Promocao promocao = new Promocao();
        promocao.setId(proximaPromocaoId++);
        promocao.setCategoria(categoria.getNome());
        promocao.setMensagem(mensagem);

        promocoes.add(promocao);

        System.out.println("\n>>> Notificando observers da categoria: "
                + categoria.getNome());

        /*
         * PADRÃO OBSERVER EM AÇÃO:
         * O Subject (Categoria) notifica apenas os Observers inscritos.
         * Nenhum outro cliente recebe esta mensagem.
         */
        categoria.notificarObservers(mensagem);

        System.out.println("\nTotal de notificações enviadas: "
                + categoria.totalObservers());
    }

    // --- CANCELAR INSCRIÇÃO ---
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

        // Remove o observer do subject
        categoria.removerObserver(cliente);
        cliente.getCategorias().remove(categoria.getNome());

        System.out.println(cliente.getNome()
                + " removido da categoria " + categoria.getNome());
    }

    // --- DEMONSTRAÇÃO DE REFLECTION ---
    static void demonstrarReflection() {

        System.out.println("\n=== DEMONSTRAÇÃO: Reflection + @Observador ===");
        System.out.println("Criando ClienteGames anotado com @Observador(categoria = \"Games\")...");

        ClienteGames clienteEspecial = new ClienteGames();
        clienteEspecial.setId(proximoClienteId++);
        clienteEspecial.setNome("Carlos (via Reflection)");
        clienteEspecial.setEmail("carlos@email.com");

        clientes.add(clienteEspecial);

        System.out.println("\n[Reflection] Verificando anotação na classe: "
                + clienteEspecial.getClass().getSimpleName());

        // Usa Reflection para registrar automaticamente
        RegistradorDeObservers.registrarAutomaticamente(clienteEspecial, categorias);

        System.out.println("\nCliente registrado via Reflection com sucesso!");
        System.out.println("Sem nenhuma configuração manual no código principal.");
    }

    // --- LISTAR CLIENTES ---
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

    // --- LISTAR PROMOÇÕES ---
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

    // --- BUSCA ---
    static Cliente buscarCliente(long id) {

        for (Cliente cliente : clientes) {
            if (cliente.getId() == id) {
                return cliente;
            }
        }
        return null;
    }

    static Categoria buscarCategoria(long id) {

        for (Categoria categoria : categorias) {
            if (categoria.getId() == id) {
                return categoria;
            }
        }
        return null;
    }

    // --- DADOS INICIAIS ---
    static void carregarDadosIniciais() {

        // Categorias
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

        // Cliente 1 — interessada em Games
        Cliente ana = new Cliente();
        ana.setId(proximoClienteId++);
        ana.setNome("Ana Silva");
        ana.setEmail("anaSilva@email.com");
        ana.adicionarCategoria("Games");
        clientes.add(ana);
        RegistradorDeObservers.registrarPorInteresse(ana, categorias);

        // Cliente 2 — interessado em Livros e Eletrônicos
        Cliente joao = new Cliente();
        joao.setId(proximoClienteId++);
        joao.setNome("João Santos");
        joao.setEmail("joao@email.com");
        joao.adicionarCategoria("Livros");
        joao.adicionarCategoria("Eletrônicos");
        clientes.add(joao);
        RegistradorDeObservers.registrarPorInteresse(joao, categorias);

        // Cliente 3 — interessada em todas as categorias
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
}
