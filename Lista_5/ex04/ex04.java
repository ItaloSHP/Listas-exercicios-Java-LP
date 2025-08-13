//Italo Sampaio Hammes Pereira

/*

Escreva um programa em Java para ler as notas da primeira e segunda avaliações de um
aluno. Calcular a média aritmética simples e escrever uma mensagem que diga se o aluno foi
ou não aprovado (considerar que nota igual ou maior que 6 o aluno é aprovado). Escrever
também a média calculada.

 */

import java.util.Scanner;

public class ex04 {
    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        System.out.print("Primeira nota: ");
        double nota1 = scanner.nextDouble();
        System.out.print("Segunda nota: ");
        double nota2 = scanner.nextDouble();

        double media = (nota1 + nota2) / 2;

        if (media >= 6) {
            System.out.println("A media das notas é " + media + " esta aprovado");
        } else {
            System.out.println("A media das notas é " + media + " esta reprovado");
        }

        scanner.close();

    }
}
