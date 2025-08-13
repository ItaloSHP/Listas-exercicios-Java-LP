//Italo Sampaio Hammes Pereira

/*

Escreva um programa que solicite ao usuário a quantidade de termos, validando a entrada, sendo
o valor negativo, solicitar nova entrada, sendo o valor ZERO, finalizar o programa, caso seja
positivo imprimir a sequência de termos: 1, 3, 5, 7, ...

 */

import java.util.Scanner;

public class ex33 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        int quantidade = -1;
        int i = 0;
        int numero = 1;

        while (true) {
            if (quantidade < 0) {
                System.out.print("Digite a quantidade de termos: ");
                quantidade = scanner.nextInt();

                if (quantidade < 0) {
                    System.out.println("Valor inválido. Digite um número positivo.");
                } else if (quantidade == 0) {
                    System.out.println("Programa finalizado.");
                    break;
                }
            } else {
                if (i < quantidade) {
                    System.out.print(numero);
                    if (i < quantidade - 1) {
                        System.out.print(", ");
                    } else {
                        System.out.println();
                    }
                    numero += 2;
                    i++;
                } else {
                    break;
                }
            }
        }
    }
}

