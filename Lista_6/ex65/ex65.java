//Italo Sampaio Hammes Pereira

/*

Solicite ao usuário a quantidade de termos que ele deseja e imprima a sequência abaixo e a
soma dos termos.
 -1  +  1  -  2  +  6  -  24  +  120  - …
  2     3     5     7     11      13

em cima sequência de Fatoriais e embaixo sequência de Primos.

 */

import java.util.Scanner;

public class ex65 {
    public static long fatorial(int n) {
        long fat = 1;
        for (int i = 2; i <= n; i++) {
            fat *= i;
        }
        return fat;
    }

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

        double soma = 0;

        System.out.print("Sequência: ");
        for (int i = 1; i <= n; i++) {
            long numFatorial = fatorial(i);
            int primo = getPrimo(i);
            double termo = (double) numFatorial / primo;

            if (i % 2 == 1) {
                System.out.print("- " + i + "!/" + primo);
                soma -= termo;
            } else {
                System.out.print(" + " + i + "!/" + primo);
                soma += termo;
            }
        }

        System.out.printf("%nSoma dos termos: %.4f%n", soma);
    }
}

