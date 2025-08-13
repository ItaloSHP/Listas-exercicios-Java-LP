//Italo Sampaio Hammes Pereira

/*

Escreva um programa para ler um vetor AD de dimensão definida e com
 elementos fornecidos pelo usuário e colocar, somente, os elementos PARES em ordem
 crescente. Ao final imprimir o vetor AD ordenado.

 */

import java.util.ArrayList;
import java.util.Collections;
import java.util.Scanner;

public class ex23 {
    public static void main(String[] args) {
        Scanner s = new Scanner(System.in);
        int n = s.nextInt();
        ArrayList<Integer> ad = new ArrayList<>();
        for (int i = 0; i < n; i++) ad.add(s.nextInt());
        ad.removeIf(x -> x % 2 != 0);
        Collections.sort(ad);
        for (int v : ad) System.out.print(v + " ");
    }
}
