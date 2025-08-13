//Italo Sampaio Hammes Pereira

/*

Escreva um programa em Java para ler 10 números. Todos os números lidos com valor inferior a 40
devem ser somados. Escreva o valor final da soma efetuada.

 */

import java.util.Scanner;

public class ex13 {
    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        double soma = 0;

        System.out.println("Digite 10 valores: ");

        for (int i = 1; i <= 10; i++) {
            System.out.print("Valor " + i + ": ");
            double valor = scanner.nextDouble();

            if (valor < 40){
                soma += valor;
            }
        }

        System.out.printf("\nA soma dos valores menores que 40 e: %.2f\n", soma);

    }
}
