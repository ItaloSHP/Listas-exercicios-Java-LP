//Italo Sampaio Hammes Pereira

/*

Escreva um programa que calcule e escreva a quantidade de letras maiúsculas de uma
 frase fornecida pelo usuário.

 */

import java.util.Scanner;

public class ex10 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Frase: ");
        String frase = sc.nextLine();

        int maiusculas = 0;
        for (char c : frase.toCharArray()) {
            if (Character.isUpperCase(c)) maiusculas++;
        }

        System.out.println("Maiusculas: " + maiusculas);
    }
}
