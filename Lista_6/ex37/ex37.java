//Italo Sampaio Hammes Pereira

/*

Escreva um programa que solicite ao usuário a quantidade de termos, validando a entrada, sendo
o valor negativo, solicitar nova entrada, sendo o valor ZERO, finalizar o programa, caso seja
positivo imprimir a sequência de termos: 1, 1/2, 2/3, 3/4, 4/5, ...

 */

import java.util.Scanner;

public class ex37 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        int quantidade = -1;
        int numerador = 1;
        int denominador = 1;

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
                if (numerador <= quantidade) {
                    System.out.print(numerador + "/" + denominador);
                    if (numerador < quantidade) {
                        System.out.print(", ");
                    } else {
                        System.out.println();
                    }
                    numerador++;
                    denominador++;
                } else {
                    break;
                }
            }
        }
    }
}

