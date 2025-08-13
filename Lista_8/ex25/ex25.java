//Italo Sampaio Hammes Pereira

/*

Escreva um programa para ler um vetor AF de dimensão definida e com elementos
 fornecidos pelo usuário e ordenar crescente de forma crescente os elementos ÍMPARES
 e decrescente os elementos PARES. Ao final imprimir o vetor AF ordenado.

 */

import java.util.ArrayList;
import java.util.Collections;
import java.util.Scanner;

public class ex25 {
    public static void main(String[] args) {
        Scanner s = new Scanner(System.in);
        int n = s.nextInt();
        ArrayList<Integer> af = new ArrayList<>();
        for (int i = 0; i < n; i++) af.add(s.nextInt());
        ArrayList<Integer> imp = new ArrayList<>();
        ArrayList<Integer> par = new ArrayList<>();
        for (int x : af) if (x % 2 == 0) par.add(x); else imp.add(x);
        Collections.sort(imp);
        Collections.sort(par, Collections.reverseOrder());
        ArrayList<Integer> res = new ArrayList<>();
        res.addAll(imp);
        res.addAll(par);
        for (int v : res) System.out.print(v + " ");
    }
}
