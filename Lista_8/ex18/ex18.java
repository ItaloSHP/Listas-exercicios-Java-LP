//Italo Sampaio Hammes Pereira

/*

Escreva um programa para solicitar ao usuário a quantidade de
 elementos da sequência de Fatoriais (N<=15) e gerar um vetor Y com os
 elementos da sequência e imprimir o vetor.

 */

import java.util.Scanner;

public class ex18 {
    static long fat(int x) {
        long r = 1;
        for (int i = 2; i <= x; i++) r *= i;
        return r;
    }
    public static void main(String[] args) {
        Scanner s = new Scanner(System.in);
        int n = s.nextInt();
        long[] y = new long[n];
        for (int i = 0; i < n; i++) y[i] = fat(i + 1);
        for (long z : y) System.out.print(z + " ");
    }
}
