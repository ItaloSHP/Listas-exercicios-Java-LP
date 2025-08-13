//Italo Sampaio Hammes Pereira

/*

Desenvolva um programa em Java que receba o preço de um produto e seu código de
origem e mostre o preço do produto junto de sua procedência, o valor calculado do frete e o
valor final a ser pago pelo produto, conforme tabela a seguir:

Código de Origem | Regiao     | Frete
                 |            |
1                | Norte      | 10%
2, 5, 9          | Sul        | 3%
3, 10 até 15     | Leste      | 1,2%
7 ou 20          | Oeste      | 7,3%
Qualquer outro   | Importado  | 22,2%

 */

import java.util.Scanner;

public class ex12 {
    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        System.out.print("Digite o preco do produto: R$ ");
        double precoProduto = scanner.nextDouble();

        System.out.print("Digite o codigo de origem do produto: ");
        int codigoOrigem = scanner.nextInt();

        double fretePercentual;
        String procedencia;

        if (codigoOrigem == 1) {
            procedencia = "Norte";
            fretePercentual = 0.10;
        } else if (codigoOrigem == 2 || codigoOrigem == 5 || codigoOrigem == 9) {
            procedencia = "Sul";
            fretePercentual = 0.03;
        } else if (codigoOrigem >= 3 && codigoOrigem <= 15) {
            procedencia = "Leste";
            fretePercentual = 0.012;
        } else if (codigoOrigem == 7 || codigoOrigem == 20) {
            procedencia = "Oeste";
            fretePercentual = 0.073;
        } else {
            procedencia = "Importado";
            fretePercentual = 0.222;
        }

        double valorFrete = precoProduto * fretePercentual;
        double precoFinal = precoProduto + valorFrete;

        System.out.printf("Preco do produto: R$ %.2f\n", precoProduto);
        System.out.println("Procedencia: " + procedencia);
        System.out.printf("Valor do frete: R$ %.2f\n", valorFrete);
        System.out.printf("Valor final a ser pago: R$ %.2f\n", precoFinal);

        scanner.close();

    }
}
