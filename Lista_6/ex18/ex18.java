//Italo Sampaio Hammes Pereira

/*

Uma loja está levantando o valor total de todas as mercadorias em estoque. Escreva um programa em
Java que permita a entrada das seguintes informações: a) o número total de mercadorias no estoque; b) o
valor de cada mercadoria. Ao final imprimir o valor total em estoque e a média de valor das mercadorias.

 */

import java.util.Scanner;

public class ex18 {
    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        int mercadoria;
        double somaTotal = 0, media, valorMercadoria;

        System.out.print("Qual o numero de mercadorias: ");
        mercadoria = scanner.nextInt();

        for (int i = 1; i <= mercadoria ; i++){
            System.out.print("Mercadoria " + i + ": ");
            valorMercadoria = scanner.nextDouble();
            somaTotal += valorMercadoria;
        }

        media = somaTotal / mercadoria;

        System.out.println("O numero total de mercadoria e: " + mercadoria);
        System.out.println("O valor total de mercadorias e: " + somaTotal);
        System.out.println("A media de valor entre as mercadorias e: " + media);

    }
}
