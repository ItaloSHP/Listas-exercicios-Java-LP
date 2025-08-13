//Italo Sampaio Hammes Pereira

/*

Escreva um programa em Java para ler o ano atual e o ano de nascimento de uma pessoa.
Escrever uma mensagem que diga se ela poderá ou não votar este ano (não é necessário
considerar o mês em que a pessoa nasceu).

 */

import java.util.Scanner;

public class ex05 {
    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        System.out.print("Ano atual: ");
        int data1 = scanner.nextInt();
        System.out.print("Ano de nascimento: ");
        int data2 = scanner.nextInt();

        int idd = (data1 - data2);

        System.out.println("A idade da pessoa é de: " + idd);

        if (idd >= 16 && idd < 18 ) {
            System.out.println("A pessoa pode votar");
        } else if (idd > 18){
            System.out.println("A pessoa deve votar");
        } else {
            System.out.println("A pessoa ainda nao pode votar");
        }

        scanner.close();

    }
}
