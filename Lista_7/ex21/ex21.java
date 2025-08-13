//Italo Sampaio Hammes Pereira

/*

Escreva um programa que receba uma frase, imprima cada palavras desta frase em uma
 linha.

 */

import java.util.Scanner;

public class ex21 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Frase: ");
        String frase = sc.nextLine().trim();

        for (String palavra : frase.split("\\s+")) {
            if (!palavra.isEmpty())
                System.out.println(palavra);
        }
    }
}
