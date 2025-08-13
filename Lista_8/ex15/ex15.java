//Italo Sampaio Hammes Pereira

/*

Escreva um programa para ler um vetor de inteiros S de N elementos (N<=10) e
 imprimir o vetor lido. Ler outro vetor de inteiros T de M elementos (M<=15) e imprimir
 este vetor lido. Construir outro vetor U com todos os elementos lidos de S e de T e
 imprimir este vetor obtido. (Intercalação)

 */

import java.util.Scanner;

public class ex15 {
    public static void main(String[] args) {
        Scanner s = new Scanner(System.in);
        int n = s.nextInt();
        int[] ss = new int[n];
        for (int i = 0; i < n; i++) ss[i] = s.nextInt();
        int m = s.nextInt();
        int[] tt = new int[m];
        for (int i = 0; i < m; i++) tt[i] = s.nextInt();
        int[] u = new int[n + m];
        int i = 0, j = 0, k = 0;
        while (i < n || j < m) {
            if (i < n) u[k++] = ss[i++];
            if (j < m) u[k++] = tt[j++];
        }
        for (int v : u) System.out.print(v + " ");
    }
}

