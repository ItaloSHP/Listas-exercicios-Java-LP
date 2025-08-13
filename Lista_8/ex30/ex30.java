//Italo Sampaio Hammes Pereira

/*

Escreva um programa para gerar um vetor de double AK de dimensão e
 elementos definidos pelo usuário. Ordenar de forma crescente. Criar um
 vetor AL, tal que, este receba os elementos do vetor AK com a média entre
 cada dois elementos.
 Ex:
Quantidade de elementos do vetor AK: 5

Vetor AK [ 8.2, 10.0, 2.0, 6.0, 4.0 ]
 (vetor original - 5 elementos)
Vetor AK [ 2.0, 4.0, 6.0, 8.2, 10.0 ]
 (vetor ordenado - 5 elementos)
 Vetor AL [ 2.0, 3.0, 4.0, 5.0, 6.0, 7.1, 8.2, 9.1, 10.0 ]
(vetor com as médias - 9 elementos)

 */

import java.util.Arrays;
import java.util.Scanner;

public class ex30 {
    public static void main(String[] args) {
        Scanner s = new Scanner(System.in);
        int n = s.nextInt();
        double[] ak = new double[n];
        for (int i = 0; i < n; i++) ak[i] = s.nextDouble();
        Arrays.sort(ak);
        double[] al = new double[2 * n - 1];
        for (int i = 0; i < n; i++) al[2 * i] = ak[i];
        for (int i = 1; i < al.length; i += 2) al[i] = (al[i - 1] + al[i + 1]) / 2.0;
        System.out.println(Arrays.toString(ak));
        System.out.println(Arrays.toString(al));
    }
}
