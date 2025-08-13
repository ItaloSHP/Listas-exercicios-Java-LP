//Italo Sampaio Hammes Pereira

/*

Escreva um programa para solicitar ao usuário a quantidade de
 elementos da sequência de Fibonacci (N<=20) e gerar um vetor V com os
 elementos da sequência e imprimir o vetor.

 */

import java.util.Scanner;

public class ex16 {
    public static void main(String[] args) {
        Scanner s = new Scanner(System.in);
        int n = s.nextInt();
        int[] v = new int[n];
        if (n > 0) v[0] = 0;
        if (n > 1) v[1] = 1;
        for (int i = 2; i < n; i++) v[i] = v[i - 1] + v[i - 2];
        for (int x : v) System.out.print(x + " ");
    }
}
