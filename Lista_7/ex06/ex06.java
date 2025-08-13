//Italo Sampaio Hammes Pereira

/*

Escreva um programa que calcule e escreva a quantidade de vezes que um
 caractere fornecido pelo usuário aparece em uma frase, também, fornecida pelo
 mesmo. Nota Importante: para a contagem, o caractere pode ser maiúsculo ou
 minúsculo.

 */

import java.util.Scanner;

public class ex06 {
    public static void main(String[] args) {

        Scanner leia = new Scanner(System.in);

        int soma = 0;

        System.out.print("Digite uma frase: ");
        String frase = leia.nextLine();

        System.out.print("Qual caracter deseja contar: ");
        char letra = Character.toLowerCase(leia.next().charAt(0));

        for (int i = 0; i < frase.length(); i++) {
            char c = Character.toLowerCase(frase.charAt(i));
            if (c == letra) {
                soma++;
            }
        }

        System.out.println("A letra" + letra + " aparece " + soma + " vezes.");
    }
}