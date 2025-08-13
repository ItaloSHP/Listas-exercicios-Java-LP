//Italo Sampaio Hammes Pereira

/*

Escreva um programa para ler um vetor AA de 10 posições com
 elementos fornecidos pelo usuário e colocar os elementos em ordem
 decrescente. Ao final imprimir o vetor Z ordenado.

 */

import java.util.Arrays;
import java.util.Collections;
import java.util.Scanner;

public class ex20 {
    public static void main(String[] args) {
        Scanner s = new Scanner(System.in);
        Integer[] aa = new Integer[10];
        for (int i = 0; i < 10; i++) aa[i] = s.nextInt();
        Arrays.sort(aa, Collections.reverseOrder());
        for (int v : aa) System.out.print(v + " ");
    }
}

