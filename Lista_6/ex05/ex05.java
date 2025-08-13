//Italo Sampaio Hammes Pereira

/*

Modifique o exercício anterior para aceitar somente valores maiores que 0 para N. Caso o valor
informado (para N) não seja maior que 0, deverá ser lido um novo valor para N.

 */

import java.util.Scanner;

public class ex05 {
    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);
        int N;

        do {
            System.out.print("Digite um número inteiro maior que zero: ");
            N = scanner.nextInt();

            if (N <= 0) {
                System.out.println("Valor inválido! O número deve ser maior que zero.");
            }
        } while (N <= 0);
        int i = 1;
        while (i <= N) {
            System.out.println(i);
            i++;
        }

        scanner.close();

    }
}
