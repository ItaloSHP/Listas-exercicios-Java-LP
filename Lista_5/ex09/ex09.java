//Italo Sampaio Hammes Pereira

/*

A jornada de trabalho semanal de um funcionário é de 40 horas. O funcionário que trabalhar
mais de 40 horas receberá hora extra, cujo cálculo é o valor da hora regular com um acréscimo
de 50%. Escreva um programa em Java que leia o número de horas trabalhadas em um mês, o
salário por hora e escreva o salário total do funcionário, que deverá ser acrescido das horas
extras, caso tenham sido trabalhadas (considere que o mês possua 4 semanas exatas).

 */

import java.util.Scanner;

public class ex09 {
    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        System.out.print("Digite o numero de horas trabalhadas no mes: ");
        int horasTrabalhadas = scanner.nextInt();

        System.out.print("Digite o valor do salario por hora: ");
        double salarioHora = scanner.nextDouble();

        double salarioTotal;

        if (horasTrabalhadas <= 160) {
            salarioTotal = horasTrabalhadas * salarioHora;
        } else {
            int horasExtras = horasTrabalhadas - 160;
            double valorHoraExtra = salarioHora * 1.5;

            salarioTotal = (160 * salarioHora) + (horasExtras * valorHoraExtra);
        }

        System.out.printf("O salario total do funcionario e: R$ %.2f\n", salarioTotal);

        scanner.close();

    }
}
