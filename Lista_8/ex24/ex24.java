//Italo Sampaio Hammes Pereira

/*

Escreva um programa para ler um vetor AE de dimensão e com
 elementos fornecidos pelo usuário e colocar, somente, os elementos
 ÍMPARES em ordem decrescente. Ao final imprimir o vetor AE ordenado.

 */

import java.util.ArrayList;
import java.util.Collections;
import java.util.Scanner;

public class ex24 {
    public static void main(String[] args) {
        Scanner s = new Scanner(System.in);
        int n = s.nextInt();
        ArrayList<Integer> ae = new ArrayList<>();
        for (int i = 0; i < n; i++) ae.add(s.nextInt());
        ae.removeIf(x -> x % 2 == 0);
        Collections.sort(ae, Collections.reverseOrder());
        for (int v : ae) System.out.print(v + " ");
    }
}
