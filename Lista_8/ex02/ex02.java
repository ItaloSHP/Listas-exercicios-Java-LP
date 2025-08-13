//Italo Sampaio Hammes Pereira

/*

Escreva um programa para ler um vetor B de 15 posições e imprimir em
 ordem invertida.

 */

import java.util.Scanner;

public class ex02 {
    public static void main(String[] args) {
        Scanner s = new Scanner(System.in);
        int[] b = new int[15];
        for (int i = 0; i < 15; i++) b[i] = s.nextInt();
        for (int i = 14; i >= 0; i--) System.out.print(b[i] + " ");
    }
}
