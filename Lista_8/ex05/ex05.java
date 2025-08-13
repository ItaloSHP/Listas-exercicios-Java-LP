//Italo Sampaio Hammes Pereira

/*

Escreva um programa para ler 2 vetores de dimensão n (n<=15) e calcular a soma
 entre eles gerando um terceiro vetor de mesma dimensão.

 */

import java.util.Scanner;

public class ex05 {
    public static void main(String[] args) {
        Scanner s = new Scanner(System.in);
        int n = s.nextInt();
        int[] a = new int[n];
        int[] b = new int[n];
        int[] c = new int[n];
        for (int i = 0; i < n; i++) a[i] = s.nextInt();
        for (int i = 0; i < n; i++) b[i] = s.nextInt();
        for (int i = 0; i < n; i++) c[i] = a[i] + b[i];
        for (int v : c) System.out.print(v + " ");
    }
}

