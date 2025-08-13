//Italo Sampaio Hammes Pereira

/*

Desenvolva um programa que leia uma String (que representa uma sequência de dígitos
 0's e 1's) e que determine o tamanho da maior sequência consecutiva de números 1 existente
 na String. No exemplo seguinte a maior cadeia consecutiva de números 1 tem tamanho 8
 (oito).
 00101010011011010000101110111111110110100101100

 */

import java.util.Scanner;

public class ex24 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Sequencia de 0/1: ");
        String seq = sc.nextLine().trim();

        int atual = 0, max = 0;
        for (char c : seq.toCharArray()) {
            if (c == '1') {
                atual++;
                if (atual > max) max = atual;
            } else {
                atual = 0;
            }
        }
        System.out.println("Maior sequencia de 1's: " + max);
    }
}
