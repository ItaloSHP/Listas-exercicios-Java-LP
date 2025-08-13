//Italo Sampaio Hammes Pereira

/*

Escreva um programa para ler um vetor Z de 10 posições com elementos
 fornecidos pelo usuário e colocar os elementos em ordem crescente. Ao final imprimir
 o vetor Z ordenado.

 */

import java.util.Arrays;
import java.util.Scanner;

public class ex19 {
    public static void main(String[] args) {
        Scanner s = new Scanner(System.in);
        int[] z = new int[10];
        for (int i = 0; i < 10; i++) z[i] = s.nextInt();
        Arrays.sort(z);
        for (int v : z) System.out.print(v + " ");
    }
}
