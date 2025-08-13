//Italo Sampaio Hammes Pereira

/*

Escreva um programa para ler 2 vetores de dimensão n (n<=15) e
 comparar os elementos do primeiro vetor com o segundo e informar a
 posição em que os elementos são iguais.

 */

import java.util.Scanner;

public class ex06 {
    public static void main(String[] args) {
        Scanner s = new Scanner(System.in);
        int n = s.nextInt();
        int[] a = new int[n];
        int[] b = new int[n];
        for (int i = 0; i < n; i++) a[i] = s.nextInt();
        for (int i = 0; i < n; i++) b[i] = s.nextInt();
        for (int i = 0; i < n; i++) if (a[i] == b[i]) System.out.print(i + " ");
    }
}
