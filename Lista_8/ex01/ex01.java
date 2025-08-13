//Italo Sampaio Hammes Pereira

/*

Escreva um programa para ler um vetor A de 15 posições e imprimir seus
 elementos.

*/

import java.util.Scanner;

public class ex01 {
    public static void main(String[] args) {
        Scanner s = new Scanner(System.in);
        int[] a = new int[15];
        for (int i = 0; i < 15; i++) a[i] = s.nextInt();
        for (int v : a) System.out.print(v + " ");
    }
}
