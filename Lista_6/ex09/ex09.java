//Italo Sampaio Hammes Pereira

/*

Escreva um programa em Java para ler 10 valores e escrever quantos desses valores lidos estão no
intervalo [10,20] (incluindo os valores 10 e 20 no intervalo) e quantos deles estão fora deste intervalo.

 */

import java.util.Scanner;

public class ex09 {
    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);
        int dentroDoIntervalo = 0;
        int foraDoIntervalo = 0;

        System.out.println("Digite 10 números inteiros:");

        for (int i = 1; i <= 10; i++) {
            System.out.print("Valor " + i + ": ");
            int valor = scanner.nextInt();

            if (valor >= 10 && valor <= 20) {
                dentroDoIntervalo++;
            } else {
                foraDoIntervalo++;
            }
        }

        System.out.println("\nQuantidade de valores no intervalo [10, 20]: " + dentroDoIntervalo);
        System.out.println("Quantidade de valores fora do intervalo: " + foraDoIntervalo);

        scanner.close();

    }
}
