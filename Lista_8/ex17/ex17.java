//Italo Sampaio Hammes Pereira

/*

Escreva um programa para solicitar ao usuário a quantidade de elementos da
 sequência de Primos (N<=20) e gerar um vetor X com os elementos da sequência e
 imprimir o vetor.

 */

import java.util.Scanner;

public class ex17 {
    static boolean primo(int x) {
        if (x < 2) return false;
        for (int i = 2; i * i <= x; i++) if (x % i == 0) return false;
        return true;
    }
    public static void main(String[] args) {
        Scanner s = new Scanner(System.in);
        int n = s.nextInt(), x = 2, k = 0;
        int[] v = new int[n];
        while (k < n) {
            if (primo(x)) v[k++] = x;
            x++;
        }
        for (int y : v) System.out.print(y + " ");
    }
}
