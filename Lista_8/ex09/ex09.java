//Italo Sampaio Hammes Pereira

/*

Escreva um programa para ler 5 elementos do vetor G de inteiros. Criar e imprimir
um novo vetor H, tal que, este seja formado pelos elementos pares do vetor G lido
Supor que o vetor poderá não ter nenhum elemento com esta propriedade e neste
caso, mostrar uma mensagem e encerrar o programa.

 */

import java.util.Scanner;

public class ex09 {
    public static void main(String[] args) {
        Scanner s = new Scanner(System.in);
        int[] g = new int[5];
        int[] h = new int[5];
        int k = 0;
        for (int i = 0; i < 5; i++) g[i] = s.nextInt();
        for (int v : g) if (v % 2 == 0) h[k++] = v;
        if (k == 0) System.out.println("nenhum");
        else for (int i = 0; i < k; i++) System.out.print(h[i] + " ");
    }
}

