//Italo Sampaio Hammes Pereira

/*

Escreva um programa que leia uma cadeia de caracteres qualquer é determine se a
 palavra lida representa um palíndromo ou não (exemplo de palavras palíndromas: ovo, natan,
 sos, arara, etc).

 */

import java.util.Scanner;

public class ex19 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Palavra: ");
        String palavra = sc.nextLine().toLowerCase();

        String reverso = new StringBuilder(palavra).reverse().toString();
        System.out.println(palavra.equals(reverso) ? "Palindromo." : "Nao e palindromo.");
    }
}
