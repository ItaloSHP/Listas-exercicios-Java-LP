//Italo Sampaio Hammes Pereira

/*

Escreva um programa que receba uma frase, conte e imprima o número de palavras desta
 frase.

 */

import java.util.Scanner;

public class ex20 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Frase: ");
        String frase = sc.nextLine().trim();

        if (frase.isEmpty()) {
            System.out.println("0 palavras");
        } else {
            String[] palavras = frase.split("\\s+");
            System.out.println("Palavras: " + palavras.length);
        }
    }
}

