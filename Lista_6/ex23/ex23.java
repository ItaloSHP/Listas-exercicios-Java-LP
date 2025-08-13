//Italo Sampaio Hammes Pereira

/*

A prefeitura de uma cidade deseja fazer uma pesquisa entre seus habitantes. Escreva um programa em
Java para coletar dados sobre o salário e número de filhos de cada habitante e após as leituras, escrever:
a) Média de salário da população;
b) Média do número de filhos;
c) Maior salário dos habitantes;
d) Percentual de pessoas com salário menor que R$ 150,00.

Obs.: O final das leituras dos dados se dará com a entrada de um “salário negativo”.

 */

import java.util.Scanner;

public class ex23 {
    public static void main(String[] args) {

        Scanner leia  = new Scanner(System.in);

        int habitantes = 0, salario, somaSalario = 0,  filhos = 0, somaFilhos = 0, menor = 0, maior = Integer.MIN_VALUE, codigoMaior = 0;
        double mediaSalario, percentual, mediaFilhos;


        System.out.print("Qual a quantidade de habitantes: ");
        habitantes = leia.nextInt();

        for (int i = 1 ; i <= habitantes ; i++ ){
            System.out.print("Salario do habitante " + i + ":");
            salario = leia.nextInt();
            somaSalario += salario;

            System.out.print("Quantidade de filhos para o habitante " + i + ":");
            filhos = leia.nextInt();
            somaFilhos += filhos;

            if (salario > maior) {
                maior = salario;
            }

            if (salario <= 150){
                menor++;
            }
        }

        percentual = (double)(menor * 100) / habitantes;

        mediaSalario = (double)somaSalario / habitantes;
        mediaFilhos = somaFilhos / habitantes;

        System.out.println("A media de salario da populacao e: R$" + mediaSalario);
        System.out.println("A media do numero de filhos: " + mediaFilhos);
        System.out.println("O maior salario e de : R$" + maior);
        System.out.println("Percentual de pessoas com salario menor que R$ 150,00: " + percentual + "  %");

    }
}
