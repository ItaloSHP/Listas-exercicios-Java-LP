//Italo Sampaio Hammes Pereira

/*

Escreva um programa para ler dois vetores PA e PB de inteiros de 5
 elementos e imprimir os vetores lidos. Construir outro vetor PC de tamanho
 10, com todos os elementos lidos de PA e de PB e imprimir este vetor obtido.
 (Concatenação)

 */

import java.util.Scanner;

public class ex10 {
    public static void main(String[] args) {
        Scanner s = new Scanner(System.in);
        int[] pa = new int[5];
        int[] pb = new int[5];
        for (int i = 0; i < 5; i++) pa[i] = s.nextInt();
        for (int i = 0; i < 5; i++) pb[i] = s.nextInt();
        int[] pc = new int[10];
        System.arraycopy(pa, 0, pc, 0, 5);
        System.arraycopy(pb, 0, pc, 5, 5);
        for (int v : pc) System.out.print(v + " ");
    }
}
