//Italo Sampaio Hammes Pereira

/*

Escreva um programa que leia duas frases e a seguir informe se as frases fornecidas são
 iguais. Observação: realizar esta verificação caractere por caractere.

 */

import java.util.Scanner;

public class ex17 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Frase 1: ");
        String f1 = sc.nextLine();
        System.out.print("Frase 2: ");
        String f2 = sc.nextLine();

        boolean iguais = true;
        if (f1.length() != f2.length()) {
            iguais = false;
        } else {
            for (int i = 0; i < f1.length(); i++) {
                if (f1.charAt(i) != f2.charAt(i)) {
                    iguais = false;
                    break;
                }
            }
        }

        System.out.println(iguais ? "As frases sao iguais." : "As frases sao diferentes.");
    }
}
