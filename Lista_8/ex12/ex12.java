//Italo Sampaio Hammes Pereira

/*

Escreva um programa para ler um vetor de inteiros P de 10 elementos e
 imprimir o vetor lido. Ler outro vetor de inteiros Q de 15 elementos e
 imprimir este vetor lido. Construir outro vetor R com todos os elementos
 lidos de P e de Q e imprimir este vetor obtido. (Concatenação)

 */

import java.util.Scanner;

public class ex12 {
    public static void main(String[] args) {
        Scanner s = new Scanner(System.in);
        int[] p = new int[10];
        int[] q = new int[15];
        for (int i = 0; i < 10; i++) p[i] = s.nextInt();
        for (int i = 0; i < 15; i++) q[i] = s.nextInt();
        int[] r = new int[25];
        System.arraycopy(p, 0, r, 0, 10);
        System.arraycopy(q, 0, r, 10, 15);
        for (int v : r) System.out.print(v + " ");
    }
}
