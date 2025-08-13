//Italo Sampaio Hammes Pereira

/*

Crie um arquivo chamado ADivisivelPorB.java. Implemente um programa em Java que guarde
dois valores numéricos inteiros: a e b, informados pelo usuário, sendo a de 0 até 1000 (inclusos) e b
de 0 a 20 (inclusos). Valide os valores digitados pelo usuário, informando caso não sejam validos.
Valide, também, se o valor de 1 é maior ou igual ao valor de b, caso não seja, informe ao usuário.
Exiba na saída padrão a mensagem É divisível quando a for divisível por b ou a mensagem Não é
divisível, caso contrário.

*/

import java.util.Scanner;

public class ADivisivelPorB {
    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        System.out.print("Digite o valor de a (0 a 1000): ");
        int a = scanner.nextInt();

        System.out.print("Digite o valor de b (0 a 20): ");
        int b = scanner.nextInt();

        if (a < 0 || a > 1000) {
            System.out.println("Valor inválido para 'a'. Deve estar entre 0 e 1000.");
        } else if (b < 0 || b > 20) {
            System.out.println("Valor inválido para 'b'. Deve estar entre 0 e 20.");
        } else if (a < b) {
            System.out.println("O valor de 'a' deve ser maior ou igual a 'b'.");
        } else if (b == 0) {
            System.out.println("Não é possível dividir por zero.");
        } else {
            if (a % b == 0) {
                System.out.println("É divisível");
            } else {
                System.out.println("Não é divisível");
            }
        }

        scanner.close();

    }
}
