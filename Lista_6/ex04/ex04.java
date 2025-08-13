//Italo Sampaio Hammes Pereira

/*

Escreva um programa em Java para ler um valor N e imprimir todos os valores inteiros entre 1 (inclusive)
e N (inclusive). Considere que o N será sempre maior que ZERO.

 */

import java.util.Scanner;

public class ex04 {
    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        System.out.print("Digite um número inteiro maior que zero: ");
        int N = scanner.nextInt();

        if (N > 0) {
            int i = 1;
            while (i <= N) {
                System.out.println(i);
                i++;
            }
        } else {
            System.out.println("O número deve ser maior que zero.");
        }

        scanner.close();


    }
}
