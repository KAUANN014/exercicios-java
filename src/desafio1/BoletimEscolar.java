package desafio1;

import java.util.Scanner;

public class BoletimEscolar {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String opcao;

        do {
            double somaTurma = 0;

            for (int i = 1; i <= 5; i++) {
                System.out.println("\nAluno " + i + ":");
                System.out.print("Nome: ");
                String nome = sc.nextLine();

                double somaNotas = 0;
                for (int j = 1; j <= 3; j++) {
                    System.out.print("Nota " + j + ": ");
                    double nota = sc.nextDouble();
                    somaNotas += nota;
                }
                sc.nextLine();

                double media = somaNotas / 3;
                somaTurma += media;

                String status = (media >= 6) ? "Aprovado" : "Reprovado";

                System.out.printf("Média de %s: %.2f (%s)%n", nome, media, status);
            }

            double mediaTurma = somaTurma / 5;
            System.out.printf("\nMédia geral da turma: %.2f%n", mediaTurma);

            System.out.print("\nDeseja repetir o processo? (digite 'sair' para encerrar): ");
            opcao = sc.nextLine();

        } while (!opcao.equalsIgnoreCase("sair"));

        System.out.println("\nEncerrando o sistema...");
        sc.close();
    }
}
