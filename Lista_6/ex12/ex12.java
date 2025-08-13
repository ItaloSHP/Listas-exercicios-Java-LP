//Italo Sampaio Hammes Pereira

/*

Escreva um programa em Java para ler 10 números e ao final da leitura escrever a soma total dos 10
números lidos.

 */

import java.util.Scanner;

public class ex12 {
    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);
        double soma = 0;

        System.out.println("Digite 10 numeros:");

        for (int i = 1; i <= 10; i++) {
            System.out.print("Valor " + i + ": ");
            double valor = scanner.nextDouble();
            soma += valor;
        }

        System.out.printf("\nA som dos valores e: %.2f\n", soma);

    }
}
