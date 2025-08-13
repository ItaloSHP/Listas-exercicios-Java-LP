//Italo Sampaio Hammes Pereira

/*

Desenvolva um programa em Java que receba dois valores numéricos e uma das opções
que representam uma das operações aritméticas (ler em String e testar como char): ‘+’ , ‘-‘, ‘*’
e ‘/’. Calcule e mostre a operação efetuada e o seu resultado.

 */

import java.util.Scanner;

public class ex11 {
    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        System.out.print("Digite o primeiro numero: ");
        double num1 = scanner.nextDouble();

        System.out.print("Digite o segundo numero: ");
        double num2 = scanner.nextDouble();

        scanner.nextLine();

        System.out.print("Digite a operacao desejada (+, -, *, /): ");
        char operacao = scanner.nextLine().charAt(0);

        double resultado;
        boolean operacaoValida = true;

        switch (operacao) {
            case '+':
                resultado = num1 + num2;
                System.out.printf("Resultado: %.2f + %.2f = %.2f\n", num1, num2, resultado);
                break;
            case '-':
                resultado = num1 - num2;
                System.out.printf("Resultado: %.2f - %.2f = %.2f\n", num1, num2, resultado);
                break;
            case '*':
                resultado = num1 * num2;
                System.out.printf("Resultado: %.2f * %.2f = %.2f\n", num1, num2, resultado);
                break;
            case '/':
                if (num2 != 0) {
                    resultado = num1 / num2;
                    System.out.printf("Resultado: %.2f / %.2f = %.2f\n", num1, num2, resultado);
                } else {
                    System.out.println("Erro: divisao por zero.");
                }
                break;
            default:
                operacaoValida = false;
                System.out.println("Operação invalida! Use apenas +, -, * ou /.");
        }

        scanner.close();

    }
}
