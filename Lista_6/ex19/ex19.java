//Italo Sampaio Hammes Pereira

/*

O mesmo exercício anterior, mas agora não será informado o número de mercadorias em estoque.
Então o funcionamento deverá ser da seguinte forma: ler o valor da mercadoria e perguntar ‘MAIS
MERCADORIAS (S/N)?’. Ao final, imprimir o valor total em estoque e a média de valor das mercadorias em
estoque.

 */

import java.util.Scanner;

public class ex19 {
    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        int quantidade = 0;
        double somaTotal = 0, valorMercadoria;
        String resposta;


        do {
            System.out.print("Valor da mercadoria: ");
            valorMercadoria = scanner.nextDouble();
            somaTotal += valorMercadoria;
            quantidade++;

            scanner.nextLine();

            System.out.print("MAIS MERCADORIAS (S/N)? ");
            resposta = scanner.nextLine().trim().toUpperCase();

            while (!resposta.equals("S") && !resposta.equals("N")) {
                System.out.print("Resposta invalida. Digite S ou N: ");
                resposta = scanner.nextLine().trim().toUpperCase();
            }

        } while (resposta.equals("S"));

        double media = somaTotal / quantidade;

        System.out.println("O numero total de mercadorias e: " + quantidade);
        System.out.println("O valor total das mercadorias e: " + somaTotal);
        System.out.println("A media do valor das mercadorias e: " + media);

    }
}
