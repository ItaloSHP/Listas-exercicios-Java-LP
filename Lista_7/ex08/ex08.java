//Italo Sampaio Hammes Pereira

/*

Escreva um programa para ler uma frase fornecida pelo usuário e contar a
 quantidade de cada caractere do alfabeto, imprimindo ao final uma listagem onde
 consta o caractere e na frente a quantidade de ocorrências. Caso a quantidade de
 ocorrências de um caractere seja zero, não apresentar o caractere na listagem. Não
 diferenciar maiúsculo de minúsculo.

 */

import java.util.Scanner;

public class ex08 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Digite uma frase: ");
        String frase = scanner.nextLine();

        int[] contagem = new int[26];

        for (int i = 0; i < frase.length(); i++) {
            char c = Character.toLowerCase(frase.charAt(i));

            if (c >= 'a' && c <= 'z') {
                contagem[c - 'a']++;
            }
        }

        System.out.println("\nContagem de letras encontradas:");
        for (int i = 0; i < 26; i++) {
            if (contagem[i] > 0) {
                char letra = (char) ('a' + i);
                System.out.println(letra + ": " + contagem[i]);
            }
        }
    }
}

