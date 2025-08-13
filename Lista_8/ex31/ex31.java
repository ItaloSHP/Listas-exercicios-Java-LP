//Italo Sampaio Hammes Pereira

/*

 Escreva um programa para criar um vetor de String AM de dimensão N definida
 pelo usuário (N<=10). Solicitar a entrada dos N valores String (palavras ou frases).
 Imprimir o vetor AM original. Ordenar o vetor de String AM de forma crescente.
 Imprimir o vetor AM ordenado.

 Ex:

Quantidade de elementos do vetor AM: 5

 Vetor AM [ “mamao”, “abacate”, “jaca”, “uva”, “banana” ]
     (vetor original - 5 elementos)
 Vetor AM [ “abatacate”, “banana”, “jaca”, “mamao”, “uva” ]
     (vetor ordenado - 5 elementos)

 */

import java.util.Arrays;
import java.util.Scanner;

public class ex31 {
    public static void main(String[] args) {
        Scanner s = new Scanner(System.in);
        int n = s.nextInt();
        String[] am = new String[n];
        s.nextLine();
        for (int i = 0; i < n; i++) am[i] = s.nextLine();
        System.out.println(Arrays.toString(am));
        Arrays.sort(am);
        System.out.println(Arrays.toString(am));
    }
}
