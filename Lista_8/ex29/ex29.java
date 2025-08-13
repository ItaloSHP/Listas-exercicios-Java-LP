//Italo Sampaio Hammes Pereira

/*

Escreva um programa para criar um vetor AJ de dimensão definida pelo usuário
 (>=10) e gerar os elementos aleatórios e não repetidos. Ordenar crescente. O usuário
 deverá, em 10 tentativas, descobrir um elemento do vetor. Caso acerte, o programa
 deverá imprimir o vetor AJ e a posição onde o elemento do usuário estava. Uma dica
 importante para aumentar a “emoção” e a dificuldade é colocar um aleatório grande.

 */

import java.security.SecureRandom;
import java.util.Arrays;
import java.util.Scanner;

public class ex29 {
    public static void main(String[] args) {
        Scanner s = new Scanner(System.in);
        int n = s.nextInt();
        SecureRandom r = new SecureRandom();
        int[] aj = new int[n];
        int i = 0;
        while (i < n) {
            int v = r.nextInt(1000) + 1;
            boolean rep = false;
            for (int j = 0; j < i; j++) if (aj[j] == v) { rep = true; break; }
            if (!rep) aj[i++] = v;
        }
        Arrays.sort(aj);
        boolean venceu = false;
        for (int t = 0; t < 10; t++) {
            int pal = s.nextInt();
            for (int j = 0; j < n; j++) if (aj[j] == pal) {
                System.out.println(Arrays.toString(aj) + " " + j);
                venceu = true;
                break;
            }
            if (venceu) break;
        }
        if (!venceu) System.out.println("falhou");
    }
}
