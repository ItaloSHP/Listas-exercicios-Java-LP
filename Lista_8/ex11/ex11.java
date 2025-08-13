//Italo Sampaio Hammes Pereira

/*

Escreva um programa para ler dois vetores QA e QB de inteiros de 5 elementos e
 imprimir os vetores lidos. Construir outro vetor QC de tamanho 10, com todos os
 elementos lidos de QA e de QB e imprimir este vetor obtido. (Intercalação)

 */

import java.util.Scanner;

public class ex11 {
    public static void main(String[] args) {
        Scanner s = new Scanner(System.in);
        int[] qa = new int[5];
        int[] qb = new int[5];
        for (int i = 0; i < 5; i++) qa[i] = s.nextInt();
        for (int i = 0; i < 5; i++) qb[i] = s.nextInt();
        int[] qc = new int[10];
        for (int i = 0; i < 5; i++) {
            qc[2 * i] = qa[i];
            qc[2 * i + 1] = qb[i];
        }
        for (int v : qc) System.out.print(v + " ");
    }
}
