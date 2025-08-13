//Italo Sampaio Hammes Pereira

/*

Escreva um programa que solicite ao usuário a quantidade de termos, validando a entrada, sendo
o valor negativo, solicitar nova entrada, sendo o valor ZERO, finalizar o programa, caso seja
positivo imprimir a sequência de termos: 1, 2, 3, ..., 10, 10, 9, 8, ..., 1. Exemplo com entrada de 20
termos.

 */

import java.util.Scanner;

public class ex40 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        int quantidade = -1;
        int i = 1;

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
                    int metade = (quantidade + 1) / 2;
                    int valor;

                    if (i <= metade) {
                        valor = i;
                    } else {
                        valor = quantidade - i + 1;
                    }

                    System.out.print(valor);
                    if (i < quantidade) {
                        System.out.print(", ");
                    } else {
                        System.out.println();
                    }
                    i++;
                } else {
                    break;
                }
            }
        }
    }
}

