//Italo Sampaio Hammes Pereira

/*

Escreva um programa para ler um vetor D de N posições, onde N é menor
 ou igual a 20 e imprimir seus elementos. O usuário deve informar o número
 de posições e os elementos. O programa deve validar a quantidade de
 posições, não permitindo que o usuário forneça um valor inválido.

 */

import java.util.Scanner;

public class ex04 {
    public static void main(String[] args) {
        Scanner s = new Scanner(System.in);
        int n;
        do n = s.nextInt(); while (n < 1 || n > 20);
        int[] d = new int[n];
        for (int i = 0; i < n; i++) d[i] = s.nextInt();
        for (int v : d) System.out.print(v + " ");
    }
}

