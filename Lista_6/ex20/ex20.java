//Italo Sampaio Hammes Pereira

/*

Escreva um programa em Java que leia 100 valores e no final, escreva o maior e o menor valor lido.

 */

import java.util.Scanner;

public class ex20 {
    public static void main(String[] args) {

        int valor = 0;
        int maior = Integer.MIN_VALUE;
        int menor = Integer.MAX_VALUE;

        Scanner scanner = new Scanner(System.in);

        for ( int i = 1 ; i <= 100 ; i++ ){
            System.out.print("Valor " + i + " :");
            valor = scanner.nextInt();

            if (valor > maior) {
                maior = valor;
            }

            if (valor < menor) {
                menor = valor;
            }
        }

        System.out.println("\nMaior valor lido: " + maior);
        System.out.println("Menor valor lido: " + menor);

    }
}
