//Italo Sampaio Hammes Pereira

/*

Escreva um programa que conte e exiba, separadamente, a quantidade de caracteres
 alfabéticos e de dígitos numéricos existentes em uma frase fornecida pelo usuário.

 */

import java.util.Scanner;

public class ex11 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Frase: ");
        String frase = sc.nextLine();

        int letras = 0, digitos = 0;
        for (char c : frase.toCharArray()) {
            if (Character.isLetter(c)) letras++;
            else if (Character.isDigit(c)) digitos++;
        }

        System.out.printf("Letras: %d%nDigitos: %d%n", letras, digitos);
    }
}
