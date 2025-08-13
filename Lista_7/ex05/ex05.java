//Italo Sampaio Hammes Pereira

/*

Escreva um programa que calcule e escreva a quantidade de vezes que o
 caractere ‘a’ aparece em uma frase fornecida pelo usuário. Nota Importante: para a
 contagem, o caractere pode ser maiúsculo ou minúsculo.

 */

import java.util.Scanner;

public class ex05 {
    public static void main(String[] args) {

        Scanner leia = new Scanner(System.in);

        int soma = 0;

        System.out.print("Digite uma frase: ");
        String frase = leia.nextLine();

        for (int i = 0; i < frase.length(); i++) {
            char c = Character.toLowerCase(frase.charAt(i));
            if (c == 'a') {
                soma++;
            }
        }

        System.out.println("A letra 'a' aparece " + soma + " vezes.");
    }
}
