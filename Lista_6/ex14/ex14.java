//Italo Sampaio Hammes Pereira

/*

Escreva um programa em Java para ler 2 valores, calcular e escrever a soma dos inteiros existentes
entre os 2 valores lidos (incluindo os valores lidos na soma). Considere que o segundo valor lido será
sempre maior que o primeiro valor lido.

 */

import java.util.Scanner;

public class ex14 {
    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        int valor1 = 0, valor2 = 0;
        int total = 0;

        System.out.print("Digite um valor: ");
        valor1 = scanner.nextInt();
        System.out.print("Digite outro valor: ");
        valor2 = scanner.nextInt();

        while (valor1 <= valor2){

            total += valor1++;
        }

        //total = valor1 + valor2 + valores;

        System.out.println(total);

    }
}
