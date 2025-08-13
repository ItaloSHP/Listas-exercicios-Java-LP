//Italo Sampaio Hammes Pereira

/*

Solicite ao usuário a quantidade de termos que ele deseja e imprima a sequência abaixo e a
soma dos termos.


2  +   4  +   6  +   8  +   10  +   12  + …
1      3      5      7       9      11

 */

import java.util.Scanner;

public class ex61 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Digite a quantidade de termos: ");
        int n = scanner.nextInt();

        int numerador = 2;
        int denominador = 3;
        double soma = 0;

        System.out.print("Sequencia: ");

        for (int i = 1; i <= n; i++) {
            System.out.print(numerador + "/" + denominador);
            if (i < n) System.out.print(" + ");

            soma += (double) numerador / denominador;

            numerador++;
            denominador++;
        }

        System.out.printf("%nSoma dos termos: %.4f%n", soma);
    }
}



