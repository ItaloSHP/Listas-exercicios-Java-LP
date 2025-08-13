//Italo Sampaio Hammes Pereira

/*

Escreva um programa em Java para ler o salário fixo e o valor das vendas efetuadas pelo
vendedor de uma empresa. Sabendo-se que ele recebe uma comissão de 3% sobre o total das
vendas até R$ 1.500,00 mais 5% sobre o que ultrapassar este valor, calcular e escrever o seu
salário total.

 */

import java.util.Scanner;

public class ex10 {
    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        System.out.print("Digite o salario fixo do vendedor: R$ ");
        double salarioFixo = scanner.nextDouble();

        System.out.print("Digite o valor total das vendas: R$ ");
        double vendas = scanner.nextDouble();

        double comissao;

        if (vendas <= 1500) {
            comissao = vendas * 0.03; // 3%
        } else {
            comissao = (1500 * 0.03) + ((vendas - 1500) * 0.05);
        }

        double salarioTotal = salarioFixo + comissao;

        System.out.printf("O salário total do vendedor e: R$ %.2f\n", salarioTotal);

        scanner.close();

    }
}
