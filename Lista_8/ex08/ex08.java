//Italo Sampaio Hammes Pereira

/*

Escreva um programa para ler 5 elementos do vetor F de inteiros. Calcular
 e imprimir a soma dos elementos ímpares. Supor que o vetor poderá não ter
 nenhum elemento com esta propriedade e neste caso, mostrar uma
 mensagem.

 */

import java.util.Scanner;

public class ex08 {
    public static void main(String[] args) {
        Scanner s = new Scanner(System.in);
        int sum = 0, cnt = 0;
        for (int i = 0; i < 5; i++) {
            int v = s.nextInt();
            if (v % 2 != 0) {
                sum += v;
                cnt++;
            }
        }
        if (cnt == 0) System.out.println("nenhum");
        else System.out.println(sum);
    }
}

