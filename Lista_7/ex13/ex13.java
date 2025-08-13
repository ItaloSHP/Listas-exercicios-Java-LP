//Italo Sampaio Hammes Pereira

/*

Escreva um programa que imprima o número de consoantes de uma frase fornecida pelo
 usuário.

 */

import java.util.Scanner;

public class ex13 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Frase: ");
        String frase = sc.nextLine().toLowerCase();

        int consoantes = 0;
        for (char c : frase.toCharArray()) {
            if (c >= 'a' && c <= 'z' && "aeiou".indexOf(c) == -1)
                consoantes++;
        }

        System.out.println("Consoantes: " + consoantes);
    }
}
