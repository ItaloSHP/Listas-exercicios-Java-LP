//Italo Sampaio Hammes Pereira

/*

Escreva um programa para ler um vetor E (de inteiros), de tamanho N (N<=20),
 determinar e imprimir o maior e o menor elemento deste vetor.

 */

import java.util.Scanner;

public class ex07 {
    public static void main(String[] args) {
        Scanner s = new Scanner(System.in);
        int n = s.nextInt();
        int[] e = new int[n];
        for (int i = 0; i < n; i++) e[i] = s.nextInt();
        int max = e[0], min = e[0];
        for (int v : e) {
            if (v > max) max = v;
            if (v < min) min = v;
        }
        System.out.println(max + " " + min);
    }
}
