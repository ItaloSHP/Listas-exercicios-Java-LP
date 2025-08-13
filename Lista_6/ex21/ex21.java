//Italo Sampaio Hammes Pereira

/*

Escreva um programa em Java para ler uma quantidade e a seguir ler esta quantidade de números.
Depois de ler todos os números o algoritmo deve apresentar na tela o maior dos números lidos e a média
dos números lidos.

 */

import java.util.Scanner;

public class ex21 {
    public static void main(String[] args) {

        Scanner leia  = new Scanner(System.in);

        int quantidade, valor = 0 , maior = Integer.MIN_VALUE, soma = 0;
        double media;

        System.out.print("Qual a quantidade de numeros que deseja inserir: ");
        quantidade = leia.nextInt();

        for (int i = 1 ; i <= quantidade ; i++ ){
            System.out.print("Valor " + i + ":");
            valor = leia.nextInt();
            soma += valor;

            if (valor > maior) {
                maior = valor;
            }

        }

        media = (double)soma / quantidade;

        System.out.println("A soma de todos os valores: " + soma);
        System.out.println("A media dos valores: " + media);
        System.out.println("O maior numero: " + maior);

    }
}
