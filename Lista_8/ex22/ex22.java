//Italo Sampaio Hammes Pereira

/*

Escreva um programa para ler um vetor AC de N posições, onde N é
 menor ou igual a 20 e imprimir seus elementos. O usuário deve informar o
 número de posições e um número máximo para o tamanho dos elementos. O
 programa deve validar a entrada dos dados e imprimir o vetor ao final.

 */

import java.util.Scanner;

public class ex22 {
    public static void main(String[] args) {
        Scanner s = new Scanner(System.in);
        int n;
        do n = s.nextInt(); while (n < 1 || n > 20);
        int max = s.nextInt();
        int[] ac = new int[n];
        for (int i = 0; i < n; i++) {
            int v;
            do v = s.nextInt(); while (v > max);
            ac[i] = v;
        }
        for (int v : ac) System.out.print(v + " ");
    }
}
