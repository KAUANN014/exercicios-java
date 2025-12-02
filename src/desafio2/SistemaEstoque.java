package desafio2;

import java.util.*;

public class SistemaEstoque {
    private static Set<Produto> estoque = new HashSet<>();
    private static Scanner scanner = new Scanner(System.in);

    public static void main(String[] args) {
        int opcao;
        do {
            System.out.println("\n===== SISTEMA DE ESTOQUE =====");
            System.out.println("1 - Cadastrar produto");
            System.out.println("2 - Listar produtos");
            System.out.println("3 - Buscar produto");
            System.out.println("4 - Atualizar quantidade");
            System.out.println("5 - Calcular valor total em estoque");
            System.out.println("6 - Relatório (Map)");
            System.out.println("0 - Sair");
            System.out.print("Escolha: ");
            opcao = scanner.nextInt();
            scanner.nextLine();

            switch (opcao) {
                case 1 -> cadastrarProduto();
                case 2 -> listarProdutos();
                case 3 -> buscarProduto();
                case 4 -> atualizarQuantidade();
                case 5 -> calcularValorTotal();
                case 6 -> gerarRelatorio();
                case 0 -> System.out.println("Saindo...");
                default -> System.out.println("Opção inválida!");
            }
        } while (opcao != 0);
    }

    private static void cadastrarProduto() {
        try {
            System.out.print("Nome: ");
            String nome = scanner.nextLine();
            System.out.print("Preço: ");
            double preco = scanner.nextDouble();
            System.out.print("Quantidade: ");
            int quantidade = scanner.nextInt();
            scanner.nextLine();

            Produto novo = new Produto(nome, preco, quantidade);

            if (estoque.add(novo)) {
                System.out.println(" Produto cadastrado!");
            } else {
                System.out.println(" Produto já existe!");
            }
        } catch (Exception e) {
            System.out.println("Erro ao cadastrar: " + e.getMessage());
            scanner.nextLine();
        }
    }

    private static void listarProdutos() {
        if (estoque.isEmpty()) {
            System.out.println("Nenhum produto cadastrado.");
            return;
        }
        estoque.forEach(System.out::println);
    }

    private static Produto localizarProdutoPorNome() {
        System.out.print("Digite o nome do produto: ");
        String nome = scanner.nextLine();
        return estoque.stream()
                .filter(p -> p.getNome().equalsIgnoreCase(nome))
                .findFirst()
                .orElse(null);
    }

    private static void buscarProduto() {
        Produto produto = localizarProdutoPorNome();
        if (produto != null) {
            System.out.println(produto);
        } else {
            System.out.println("Produto não encontrado!");
        }
    }

    private static void atualizarQuantidade() {
        Produto produto = localizarProdutoPorNome();

        if (produto != null) {
            System.out.print("Nova quantidade: ");
            int novaQtd = scanner.nextInt();
            scanner.nextLine();
            try {
                produto.setQuantidade(novaQtd);
                System.out.println(" Quantidade atualizada!");
            } catch (Exception e) {
                System.out.println("Erro: " + e.getMessage());
            }
        } else {
            System.out.println("Produto não encontrado!");
        }
    }

    private static void calcularValorTotal() {
        double total = estoque.stream()
                .mapToDouble(Produto::valorTotal)
                .sum();
        System.out.printf(" Valor total em estoque: R$ %.2f%n", total);
    }

    private static void gerarRelatorio() {
        System.out.println("\n===== RELATÓRIO (Map) =====");
        estoque.forEach(p ->
                System.out.println(p.getNome() + " → " + p.getQuantidade() + " unidades")
        );
    }
}
