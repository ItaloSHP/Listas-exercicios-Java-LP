//Italo Sampaio Hammes Pereira

/*

Escreva um programa que conta e exibe a quantidade de vezes que cada vogal ocorre em
 uma frase fornecida pelo usuário.

 */

import java.util.Scanner;

public class ex12 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Frase: ");
        String frase = sc.nextLine().toLowerCase();

        int a=0, e=0, i=0, o=0, u=0;
        for (char c : frase.toCharArray()) {
            switch (c) {
                case 'a': a++; break;
                case 'e': e++; break;
                case 'i': i++; break;
                case 'o': o++; break;
                case 'u': u++; break;
            }
        }

        System.out.printf("a:%d e:%d i:%d o:%d u:%d%n", a, e, i, o, u);
    }
}
