//Italo Sampaio Hammes Pereira

/*

Escreva um programa em Java para ler o número de alunos existentes em uma turma e, após isto, ler as
notas destes alunos, calcular e escrever a média aritmética dessas notas lidas.

 */

import java.util.Scanner;

public class ex11 {
    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        System.out.println("Digite o numero de alunos: ");
        int aluno = scanner.nextInt();

        double nota = 0;
        System.out.println("Digite a nota de cada aluno: ");

        for ( int i = 1; i <= aluno; i++){
            System.out.print("Nota " + i + ": ");
            double valor = scanner.nextDouble();
            nota += valor;
        }

        double media = nota / aluno;

        System.out.printf("\nA media aritmetica dos alunos e: %.2f\n", media);

    }
}
