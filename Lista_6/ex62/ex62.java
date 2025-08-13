//Italo Sampaio Hammes Pereira

/*

Solicite ao usuário a quantidade de termos que ele deseja e imprima a sequência abaixo e a
soma dos termos.


 2  -  4  +  6  -  8  +  10  -  12  + …
 1     3     5     7      9     11

 */

import java.util.Scanner;

public class ex62 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Digite a quantidade de termos: ");
        int n = scanner.nextInt();

        int numerador = 2;
        int denominador = 1;
        double soma = 0;

        System.out.print("Sequencia: ");
        for (int i = 1; i <= n; i++) {
            double termo = (double) numerador / denominador;

            if (i % 2 == 0) {
                System.out.print(" - " + numerador + "/" + denominador);
                soma -= termo;
            } else {
                if (i != 1) System.out.print(" + ");
                System.out.print(numerador + "/" + denominador);
                soma += termo;
            }

            numerador += 2;
            denominador += 2;
        }

        System.out.printf("%nSoma dos termos: %.4f%n", soma);
    }
}

