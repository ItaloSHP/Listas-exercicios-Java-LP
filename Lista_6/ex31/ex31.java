// Ítalo Sampaio Hammes Pereira

/*

Escreva um programa que solicite ao usuário a quantidade de termos, validando a entrada, sendo
o valor negativo, solicitar nova entrada, sendo o valor ZERO, finalizar o programa, caso seja
positivo imprimir a sequência de termos: 1, 2, 3, 4, ...

 */

import java.util.Scanner;

public class ex31 {
    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        int resposta = -1;

        int contador = 1;

        while (true) {

            if (contador == 1) {
                System.out.print("Qual a quantidade de termos deseja imprimir: ");
                resposta = scanner.nextInt();

                if (resposta < 0) {
                    System.out.println("Valor inválido. Digite um número positivo.");
                    continue;
                } else if (resposta == 0) {
                    System.out.println("Programa finalizado.");
                    break;
                }
            }

            System.out.print(contador + " ");
            contador++;

            if (contador > resposta) {
                System.out.println();
                contador = 1;
            }

        }

    }
}