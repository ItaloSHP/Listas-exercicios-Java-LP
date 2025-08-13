//Italo Sampaio Hammes Pereira

/*

Da mesma forma que o exercício anterior, implemente um programa para criptografar e
descriptografar utilizando a cifra ROT-13.

 */

import java.util.Scanner;

public class ex30 {
    private static char rot13(char c) {
        if (c >= 'a' && c <= 'z') return (char) ((c - 'a' + 13) % 26 + 'a');
        if (c >= 'A' && c <= 'Z') return (char) ((c - 'A' + 13) % 26 + 'A');
        return c;
    }

    private static String aplica(String txt) {
        StringBuilder sb = new StringBuilder();
        for (char c : txt.toCharArray()) sb.append(rot13(c));
        return sb.toString();
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        while (true) {
            System.out.print("\n1‑Criptografar  2‑Descriptografar  3‑Sair: ");
            String op = sc.nextLine();
            if ("3".equals(op)) break;
            if (!op.equals("1") && !op.equals("2")) { System.out.println("Opcao invalida!"); continue; }

            System.out.print("Texto: ");
            String entrada = sc.nextLine();
            System.out.println("Resultado: " + aplica(entrada));
        }
    }
}
