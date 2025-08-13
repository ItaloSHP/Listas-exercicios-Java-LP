//Italo Sampaio Hammes Pereira

/*

Escreva um programa em Java para ler um valor e escrever se é positivo ou negativo
(considere o valor zero como positivo).

 */

import java.util.Scanner;

public class ex02 {
    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        System.out.print("Digite um valor: ");
        int valor = scanner.nextInt();

        if (valor >= 0){
            System.out.println("O valor e positivo");
        } else {
            System.out.println("O valor e negativo");
        }

        scanner.close();

    }
}
