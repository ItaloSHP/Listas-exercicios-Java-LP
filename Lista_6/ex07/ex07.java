//Italo Sampaio Hammes Pereira

/*

Escreva um programa em Java para ler um valor inteiro (aceitar somente valores entre 1 e 10) e escrever
a tabuada de 1 a 10 do valor lido.

 */

import java.util.Scanner;

public class ex07 {
    public static void main(String[] args) {

        Scanner leia = new Scanner(System.in);

        int numero   = 0, // usuario informa
                tabuada  = 0, // numero * contador
                contador = 0; // 0 ate 10

        System.out.println("Escolha um numero de 1 a 10: ");
        numero = leia.nextInt();

        if (numero >= 1 && numero <= 10){

            while (contador <= 10) {

                tabuada = numero * contador;

                System.out.println(numero + " x " + contador + " = " + tabuada);

                contador ++;
            }
        }else {
            System.out.println("O numero deve estar entre 1 e 10! ");
        }

    }
}
