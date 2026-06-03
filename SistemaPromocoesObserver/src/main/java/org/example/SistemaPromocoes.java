package org.example;

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

/*
 * Problema:
 * Toda promoção é enviada para todos os clientes,
 * independentemente dos seus interesses.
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
            System.out.println("0 - Sair");
            System.out.print("> ");

            switch (sc.nextLine()) {

                case "1" -> cadastrarCliente();

                case "2" -> cadastrarCategoria();

                case "3" -> lancarPromocao();

                case "4" -> listarClientes();

                case "5" -> listarPromocoes();

                case "0" -> {
                    System.out.println("Sistema encerrado.");
                    return;
                }

                default -> System.out.println("Opção inválida.");
            }
        }
    }

    // cadastro de cliente
    static void cadastrarCliente() {

        System.out.print("Nome: ");
        String nome = sc.nextLine();

        System.out.print("Email: ");
        String email = sc.nextLine();

        Cliente cliente = new Cliente();

        cliente.setId(proximoClienteId++);
        cliente.setNome(nome);
        cliente.setEmail(email);

        clientes.add(cliente);

        System.out.println("Cliente cadastrado com sucesso.");
    }

    // cadastro de categoria
    static void cadastrarCategoria() {

        System.out.print("Nome da categoria: ");
        String nome = sc.nextLine();

        Categoria categoria = new Categoria();

        categoria.setId(proximaCategoriaId++);
        categoria.setNome(nome);

        categorias.add(categoria);

        System.out.println("Categoria cadastrada.");
    }

    static void lancarPromocao() {

        if (categorias.isEmpty()) {
            System.out.println("Nenhuma categoria cadastrada.");
            return;
        }

        System.out.println("\n=== CATEGORIAS ===");

        for (Categoria categoria : categorias) {

            System.out.println(
                    categoria.getId()
                            + " - "
                            + categoria.getNome());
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

        int notificacoes = 0;

        for (Cliente cliente : clientes) {

            System.out.println("\n---------------------");
            System.out.println("Promoção enviada para: "
                    + cliente.getNome());

            System.out.println("Email: "
                    + cliente.getEmail());

            System.out.println("Categoria: "
                    + categoria.getNome());

            System.out.println("Mensagem: "
                    + mensagem);

            notificacoes++;
        }

        System.out.println("\nTotal de notificações enviadas: "
                + notificacoes);
    }

    static void listarClientes() {

        System.out.println("\n=== CLIENTES ===");

        if (clientes.isEmpty()) {
            System.out.println("Nenhum cliente cadastrado.");
            return;
        }

        for (Cliente cliente : clientes) {

            System.out.println(
                    cliente.getId()
                            + " - "
                            + cliente.getNome());

            System.out.println(
                    "Email: "
                            + cliente.getEmail());
        }
    }

    static void listarPromocoes() {

        System.out.println("\n=== PROMOÇÕES ===");

        if (promocoes.isEmpty()) {
            System.out.println("Nenhuma promoção cadastrada.");
            return;
        }

        for (Promocao promocao : promocoes) {

            System.out.println(
                    promocao.getId()
                            + " - "
                            + promocao.getCategoria());

            System.out.println(
                    promocao.getMensagem());
        }
    }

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

    // dados para teste
    static void carregarDadosIniciais() {

        Categoria games = new Categoria();
        games.setId(proximaCategoriaId++);
        games.setNome("Games");

        Categoria livros = new Categoria();
        livros.setId(proximaCategoriaId++);
        livros.setNome("Livros");

        categorias.add(games);
        categorias.add(livros);

        Cliente cliente = new Cliente();
        cliente.setId(proximoClienteId++);
        cliente.setNome("Ana Silva");
        cliente.setEmail("anasilva@email.com");

        clientes.add(cliente);
    }
}