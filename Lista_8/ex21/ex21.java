//Italo Sampaio Hammes Pereira

/*

 Escreva um programa para ler um vetor AB de 10 posições com elementos
 fornecidos pelo usuário. Para cada elemento ímpar encontrado, multiplique ele por
 dois, gerando assim um vetor de elementos pares e ao final exiba o resultado.

 */

import java.util.Scanner;

public class ex21 {
    public static void main(String[] args) {
        Scanner s = new Scanner(System.in);
        int[] ab = new int[10];
        for (int i = 0; i < 10; i++) ab[i] = s.nextInt();
        for (int i = 0; i < 10; i++) if (ab[i] % 2 != 0) ab[i] *= 2;
        for (int v : ab) System.out.print(v + " ");
    }
}
