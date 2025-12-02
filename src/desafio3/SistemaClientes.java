package desafio3;

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class SistemaClientes {
    private static List<Cliente> clientes = new ArrayList<>();
    private static Scanner scanner = new Scanner(System.in);

    public static void main(String[] args) {
        int opcao;

        do {
            System.out.println("\n===== SISTEMA DE CLIENTES =====");
            System.out.println("1 - Cadastrar cliente");
            System.out.println("2 - Listar clientes");
            System.out.println("3 - Atualizar email");
            System.out.println("0 - Sair");
            System.out.print("Escolha: ");
            opcao = scanner.nextInt();
            scanner.nextLine();

            switch (opcao) {
                case 1 -> cadastrarCliente();
                case 2 -> listarClientes();
                case 3 -> atualizarEmail();
                case 0 -> System.out.println("Saindo...");
                default -> System.out.println("Opção inválida!");
            }
        } while (opcao != 0);
    }

    private static void cadastrarCliente() {
        try {
            System.out.print("Nome: ");
            String nome = scanner.nextLine();

            System.out.print("Idade: ");
            int idade = scanner.nextInt();
            scanner.nextLine();

            System.out.print("Email: ");
            String email = scanner.nextLine();

            Cliente novo = new Cliente(nome, idade, email);
            clientes.add(novo);

            System.out.println("Cliente cadastrado com sucesso!");

        } catch (Exception e) {
            System.out.println("Erro ao cadastrar: " + e.getMessage());
            scanner.nextLine();
        }
    }

    private static void listarClientes() {
        if (clientes.isEmpty()) {
            System.out.println("Nenhum cliente cadastrado.");
            return;
        }

        System.out.println("\n===== LISTA DE CLIENTES =====");
        System.out.printf("%-20s | %-10s | %-25s%n", "Nome", "Idade", "Email");
        System.out.println("--------------------------------------------------------------");

        clientes.forEach(System.out::println);
    }

    private static void atualizarEmail() {
        System.out.print("Digite o nome do cliente: ");
        String nome = scanner.nextLine();

        for (Cliente c : clientes) {
            if (c.getNome().equalsIgnoreCase(nome)) {
                System.out.print("Novo email: ");
                String email = scanner.nextLine();

                try {
                    c.setEmail(email);
                    System.out.println("Email atualizado com sucesso!");
                } catch (Exception e) {
                    System.out.println("Erro: " + e.getMessage());
                }
                return;
            }
        }

        System.out.println("Cliente não encontrado!");
    }
}
