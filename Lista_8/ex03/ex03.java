//Italo Sampaio Hammes Pereira

/*

Escreva um programa para ler um vetor C de N posições, onde N é menor ou igual a
 20 e imprimir seus elementos. O usuário deve informar o número de posições e os
 elementos.

 */

import java.util.Scanner;

public class ex03 {
    public static void main(String[] args) {
        Scanner s = new Scanner(System.in);
        int n = s.nextInt();
        int[] c = new int[n];
        for (int i = 0; i < n; i++) c[i] = s.nextInt();
        for (int v : c) System.out.print(v + " ");
    }
}
