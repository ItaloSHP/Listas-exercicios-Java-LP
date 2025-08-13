//Italo Sampaio Hammes Pereira

/*

Escreva um programa em Java para ler o código e o preço de 15 produtos, calcular e escrever:
- o maior preço lido;
- a média aritmética dos preços dos produtos.

 */

import java.util.Scanner;

public class ex22 {
    public static void main(String[] args) {

        Scanner leia  = new Scanner(System.in);

        int codigo, valor = 0 , maior = Integer.MIN_VALUE, soma = 0, codigoMaior = 0;
        double media;

        for (int i = 1 ; i <= 15 ; i++ ){
            System.out.print("Codigo do produto " + i + ":");
            codigo = leia.nextInt();

            System.out.print("Valor do produto " + i + ":");
            valor = leia.nextInt();
            soma += valor;

            if (valor > maior) {
                maior = valor;
                codigoMaior = codigo;
            }
        }

        media = (double)soma / 15;

        System.out.println("O produto " + codigoMaior + " tem o maior preco que e " + maior);
        System.out.println("A media dos precos: " + media);
        System.out.println("A soma de todos os precos: " + soma);

    }
}
