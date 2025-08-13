//Italo Sampaio Hammes Pereira

/*

Escreva um programa em Java para ler as notas da 1a. e 2a. avaliações de um aluno, calcule e imprima a
média (simples) desse aluno. Só devem ser aceitos valores válidos durante a leitura (0 a 10) para cada nota.
Ao final da execução a mensagem 'NOVO CÁLCULO (S/N)?' deve ser apresentada. Se for respondido 'S' deve
retornar e executar um novo cálculo, caso contrário deverá encerrar o programa.

 */

import java.util.Scanner;

public class ex17 {
    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);
        String novoCalculo;

        do {
            int nota1, nota2;
            float media;

            do {
                System.out.print("Primeira nota do aluno (0 a 10): ");
                nota1 = scanner.nextInt();
                if (nota1 < 0 || nota1 > 10) {
                    System.out.println("Nota invalida. Digite um valor entre 0 e 10.");
                }
            } while (nota1 < 0 || nota1 > 10);

            do {
                System.out.print("Segunda nota do aluno (0 a 10): ");
                nota2 = scanner.nextInt();
                if (nota2 < 0 || nota2 > 10) {
                    System.out.println("Nota invalida. Digite um valor entre 0 e 10.");
                }
            } while (nota2 < 0 || nota2 > 10);

            media = (nota1 + nota2) / 2.0f;
            System.out.println("A media do aluno e: " + media);

            scanner.nextLine();

            System.out.print("NOVO CALCULO (S/N)? ");
            novoCalculo = scanner.nextLine().toUpperCase();

        } while (novoCalculo.equals("S"));

    }
}
