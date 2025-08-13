//Italo Sampaio Hammes Pereira

/*

Escreva um programa para ler um vetor de inteiros S de 10 elementos e
 imprimir o vetor lido. Ler outro vetor de inteiros T de 15 elementos e
 imprimir este vetor lido. Construir outro vetor U com todos os elementos
 lidos de S e de T e imprimir este vetor obtido. (Intercalação)

 */

import java.util.Scanner;

public class ex14 {
    public static void main(String[] args) {
        Scanner s = new Scanner(System.in);
        int[] ss = new int[10];
        int[] tt = new int[15];
        for (int i = 0; i < 10; i++) ss[i] = s.nextInt();
        for (int i = 0; i < 15; i++) tt[i] = s.nextInt();
        int[] u = new int[25];
        int i = 0, j = 0, k = 0;
        while (i < 10 || j < 15) {
            if (i < 10) u[k++] = ss[i++];
            if (j < 15) u[k++] = tt[j++];
        }
        for (int v : u) System.out.print(v + " ");
    }
}
