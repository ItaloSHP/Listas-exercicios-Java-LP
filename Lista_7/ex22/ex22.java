//Italo Sampaio Hammes Pereira

/*

Dados uma frase e uma palavra, escreva um programa que verifique o número de vezes
 que a palavra ocorre na frase. Exemplo: Na frase ANA E MARIANA GOSTAM DE BANANA, a
 palavra ANA ocorre 4 vezes.

 */

import java.util.Scanner;

public class ex22 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Frase: ");
        String frase = sc.nextLine().toUpperCase();

        System.out.print("Palavra a buscar: ");
        String alvo = sc.nextLine().toUpperCase();

        int contador = 0;
        for (String palavra : frase.split("\\s+")) {
            if (palavra.equals(alvo)) contador++;
        }

        System.out.printf("'%s' ocorre %d vez(es).%n", alvo, contador);
    }
}
