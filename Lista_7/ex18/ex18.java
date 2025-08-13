//Italo Sampaio Hammes Pereira

/*

Desenvolva um programa que leia uma cadeia de caracteres e através de uma mensagem
 indique se esta cadeia representa uma sequência binária de 8 bit’s ou não.
Ex: - não é uma sequência de 8bit’s: 01101, 10192898, 10001jaA- é uma sequência de 8bit’s: 01101011, 10110101, 10000000

 */

import java.util.Scanner;

public class ex18 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Cadeia: ");
        String s = sc.nextLine();

        boolean oitoBits = s.length() == 8 && s.chars().allMatch(c -> c == '0' || c == '1');
        System.out.println(oitoBits ? "E sequencia de 8bits." : "Nao e sequencia de 8bits.");
    }
}
