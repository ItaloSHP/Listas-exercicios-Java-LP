//Italo Sampaio Hammes Pereira

/*

Fazer um programa para contar quantos espaços em branco existem em uma frase
 fornecida pelo usuário.

 */

import java.util.Scanner;

public class ex09 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Frase: ");
        String frase = sc.nextLine();

        int espacos = 0;
        for (int i = 0; i < frase.length(); i++) {
            if (frase.charAt(i) == ' ') espacos++;
        }

        System.out.println("Espacos em branco: " + espacos);
    }
}
