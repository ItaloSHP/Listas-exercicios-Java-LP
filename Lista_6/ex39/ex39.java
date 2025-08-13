//Italo Sampaio Hammes Pereira

/*

Escreva um programa que solicite ao usuário a quantidade de termos, validando a entrada, sendo
o valor negativo, solicitar nova entrada, sendo o valor ZERO, finalizar o programa, caso seja
positivo imprimir a sequência de termos: 1/50 + 2/49, 3/48 + ... + 50/1. Exemplo com entrada de 50
termos. Apresentar a soma desta sequência no final.

 */

import java.util.Scanner;

public class ex39 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        int quantidade = -1;
        int i = 1;
        double soma = 0.0;

        while (true) {
            if (quantidade < 0) {
                System.out.print("Digite a quantidade de termos: ");
                quantidade = scanner.nextInt();

                if (quantidade < 0) {
                    System.out.println("Valor inválido. Digite um número positivo.");
                } else if (quantidade == 0) {
                    System.out.println("Programa finalizado.");
                    break;
                }
            } else {
                if (i <= quantidade) {
                    double termo1 = (double) i / (quantidade - i + 1);
                    double termo2 = (double) (i + 1) / (quantidade - i);
                    double somaParcial = termo1 + termo2;

                    System.out.print(String.format("%.2f + %.2f", termo1, termo2));
                    soma += somaParcial;

                    if (i + 1 < quantidade) {
                        System.out.print(", ");
                    } else {
                        System.out.println();
                    }
                    i += 2;
                } else {
                    System.out.println("Soma total: " + soma);
                    break;
                }
            }
        }
    }
}
