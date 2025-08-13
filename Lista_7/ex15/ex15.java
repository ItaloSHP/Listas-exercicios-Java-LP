//Italo Sampaio Hammes Pereira

/*

Escreva um programa que informe se em uma frase fornecida pelo usuário existem
 caracteres numéricos.

 */

import java.util.Scanner;

public class ex15 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Frase: ");
        String frase = sc.nextLine();

        boolean temDigito = frase.chars().anyMatch(Character::isDigit);
        System.out.println(temDigito ? "Contem digitos." : "Nao contem digitos.");
    }
}

