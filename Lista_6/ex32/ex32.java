// Ítalo Sampaio Hammes Pereira

/*

Escreva um programa que solicite ao usuário a quantidade de termos, validando a entrada, sendo
o valor negativo, solicitar nova entrada, sendo o valor ZERO, finalizar o programa, caso seja
positivo imprimir a sequência de termos: 0, 2, 4, 6, ...

 */

import java.util.Scanner;

public class ex32 {
    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        int resposta = -1;
        int termosImpressos = 0;
        int valor = 0;

        while (true) {

            if (termosImpressos == 0) {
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

            System.out.print(valor + " ");
            valor += 2;
            termosImpressos++;

            if (termosImpressos == resposta) {
                System.out.println();
                termosImpressos = 0;
                valor = 0;
            }
        }
    }
}
