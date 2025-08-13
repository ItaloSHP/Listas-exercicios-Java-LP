//Italo Sampaio Hammes Pereira

/*

As maçãs custam R$ 1,30 cada se forem compradas menos de uma dúzia, e R$ 1,00 se
forem compradas pelo menos 12. Escreva um programa em Java que leia o número de maçãs
compradas, calcule e escreva o custo total da compra.

 */

import java.util.Scanner;

public class ex03 {
    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        System.out.print("Digite  a quantidade de maça: ");
        int maca = scanner.nextInt();

        if (maca >= 12) {
            System.out.println("O valor total ficou: " + maca);
        } else {
            System.out.println("O valor total ficou: " + (maca * 1.30));
        }

        scanner.close();

    }
}
