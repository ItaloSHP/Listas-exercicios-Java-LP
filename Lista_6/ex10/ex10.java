//Italo Sampaio Hammes Pereira

/*

Escreva um programa em Java para ler 10 valores, calcular e escrever a média aritmética desses valores
lidos.

 */

import java.util.Scanner;

public class ex10 {
    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);
        double soma = 0;

        System.out.println("Digite 10 números:");

        for (int i = 1; i <= 10; i++) {
            System.out.print("Valor " + i + ": ");
            double valor = scanner.nextDouble();
            soma += valor;
        }

        double media = soma / 10;

        System.out.printf("\nA média aritmética dos valores é: %.2f\n", media);

        scanner.close();

    }
}
