//Italo Sampaio Hammes Pereira

/*

Escreva um programa em Java para ler 10 valores e escrever quantos desses valores lidos são
NEGATIVOS.

 */

import java.util.Scanner;

public class ex08 {
    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);
        int[] valores = new int[10];
        int negativos = 0;

        System.out.println("Digite 10 valores inteiros:");

        for (int i = 0; i < valores.length; i++) {
            System.out.print("Valor " + (i + 1) + ": ");
            valores[i] = scanner.nextInt();

            if (valores[i] < 0) {
                negativos++;
            }
        }

        System.out.println("\nQuantidade de valores negativos: " + negativos);

        scanner.close();

    }
}
