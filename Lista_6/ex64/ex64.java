//Italo Sampaio Hammes Pereira

/*

Solicite ao usuário a quantidade de termos que ele deseja e imprima a sequência abaixo e a
soma dos termos.


 1  -  1  +  2  -  3  +  5  -  8  + …
 2     3     5     7    11     13

em cima sequência de Fibonacci e embaixo sequência de Primos.

 */

import java.util.Scanner;

public class ex64 {

    public static boolean ehPrimo(int num) {
        if (num <= 1) return false;
        for (int i = 2; i <= Math.sqrt(num); i++) {
            if (num % i == 0) return false;
        }
        return true;
    }

    public static int getPrimo(int pos) {
        int count = 0, num = 2;
        while (true) {
            if (ehPrimo(num)) {
                count++;
                if (count == pos) return num;
            }
            num++;
        }
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Digite a quantidade de termos: ");
        int n = scanner.nextInt();

        int f1 = 1, f2 = 1;
        double soma = 0;

        System.out.print("Sequência: ");

        for (int i = 1; i <= n; i++) {
            int fibonacci;
            if (i == 1 || i == 2) {
                fibonacci = 1;
            } else {
                fibonacci = f1 + f2;
                f1 = f2;
                f2 = fibonacci;
            }

            int primo = getPrimo(i);
            double termo = (double) fibonacci / primo;

            if (i % 2 == 1) {
                System.out.print("- " + fibonacci + "/" + primo);
                soma -= termo;
            } else {
                System.out.print(" + " + fibonacci + "/" + primo);
                soma += termo;
            }
        }

        System.out.printf("%nSoma dos termos: %.4f%n", soma);
    }
}

