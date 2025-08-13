//Italo Sampaio Hammes Pereira

/*

Escreva um programa que informe se todos os caracteres alfabéticos de uma frase
 fornecida pelo usuário são maiúsculos.

 */

import java.util.Scanner;

public class ex16 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Frase: ");
        String frase = sc.nextLine();

        boolean todosMaiusculos = frase.chars()
                .filter(Character::isLetter)
                .allMatch(Character::isUpperCase);

        System.out.println(todosMaiusculos ?
                "Todos os caracteres alfabeticos sao maiusculos." :
                "Ha caracteres minusculos na frase.");
    }
}
