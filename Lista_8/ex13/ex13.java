//Italo Sampaio Hammes Pereira

/*

Escreva um programa para ler um vetor de inteiros P de N elementos (N<=10) e
 imprimir o vetor lido. Ler outro vetor de inteiros Q de M elementos (M<=15) e imprimir
 este vetor lido. Construir outro vetor R com todos os elementos lidos de P e de Q e
 imprimir este vetor obtido. (Concatenação)

 */

import java.util.Scanner;

public class ex13 {
    public static void main(String[] args) {
        Scanner s = new Scanner(System.in);
        int n = s.nextInt();
        int[] p = new int[n];
        for (int i = 0; i < n; i++) p[i] = s.nextInt();
        int m = s.nextInt();
        int[] q = new int[m];
        for (int i = 0; i < m; i++) q[i] = s.nextInt();
        int[] r = new int[n + m];
        System.arraycopy(p, 0, r, 0, n);
        System.arraycopy(q, 0, r, n, m);
        for (int v : r) System.out.print(v + " ");
    }
}
