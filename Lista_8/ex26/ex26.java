//Italo Sampaio Hammes Pereira

/*

Escreva um programa para ler um vetor AG de dimensão e com
 elementos fornecidos pelo usuário e colocar, somente, os elementos PRIMOS
 em ordem crescente. Ao final imprimir o vetor AG ordenado.

 */

import java.util.ArrayList;
import java.util.Collections;
import java.util.Scanner;

public class ex26 {
    static boolean primo(int x) {
        if (x < 2) return false;
        for (int i = 2; i * i <= x; i++) if (x % i == 0) return false;
        return true;
    }
    public static void main(String[] args) {
        Scanner s = new Scanner(System.in);
        int n = s.nextInt();
        ArrayList<Integer> ag = new ArrayList<>();
        for (int i = 0; i < n; i++) ag.add(s.nextInt());
        ag.removeIf(x -> !primo(x));
        Collections.sort(ag);
        for (int v : ag) System.out.print(v + " ");
    }
}
