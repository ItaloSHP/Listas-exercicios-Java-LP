//Italo Sampaio Hammes Pereira

/*

Escreva um programa para solicitar ao usuário duas Strings. Se forem de mesmo tamanho,
 concatenar seus caracteres, caso contrário, informar ao usuário.
 Ex:
 Entrada 1: banana
 Entrada 2: uva

 Saída: Erro! Entradas de tamanhos diferentes.

 Entrada 1: bananas
 Entrada 2: pitanga

 Saída: bpaintaannagsa

 */

import java.util.Scanner;

public class ex27 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Entrada 1: ");
        String s1 = sc.nextLine();
        System.out.print("Entrada 2: ");
        String s2 = sc.nextLine();

        if (s1.length() != s2.length()) {
            System.out.println("Erro! Entradas de tamanhos diferentes.");
        } else {
            StringBuilder sb = new StringBuilder();
            for (int i = 0; i < s1.length(); i++) {
                sb.append(s1.charAt(i)).append(s2.charAt(i));
            }
            System.out.println("Saida: " + sb);
        }
    }
}
