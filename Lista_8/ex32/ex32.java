//Italo Sampaio Hammes Pereira

/*

Escreva um programa para solicitar a entrada de um valor String
 (frases). Calcular a quantidade de palavras desta frase. Criar um vetor de
 String AN de dimensão N, sendo N a quantidade de palavras da frase.
 Colocar uma palavra em cada posição do vetor AN. Imprimir o vetor AN
 original. Ordenar o vetor de String AN de forma crescente. Imprimir o vetor
 AN ordenado.

 Ex:

 Frase: “joseverson perdeu o cavalo”
 Quantidade de palavras: 4

 Vetor AN [ “joseverson”, “perdeu”, “o”, “cavalo” ]
     (vetor original - 4 elementos)
 Vetor AN [ “cavalo”, “joseverson”, “o”, “perdeu” ]
     (vetor ordenado - 4 elementos)

 */

import java.util.Arrays;
import java.util.Scanner;

public class ex32 {
    public static void main(String[] args) {
        Scanner s = new Scanner(System.in);
        String frase = s.nextLine().trim();
        if (frase.isEmpty()) return;
        String[] an = frase.split("\\s+");
        System.out.println(an.length);
        System.out.println(Arrays.toString(an));
        Arrays.sort(an);
        System.out.println(Arrays.toString(an));
    }
}
