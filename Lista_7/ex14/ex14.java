//Italo Sampaio Hammes Pereira

/*

Escreva um programa para ler uma frase e um caractere. Sempre que o caractere lido
 aparecer na frase ele deve ser substituído por asterisco. Por exemplo, se os valores fornecidos
 fossem para a frase: o dia esta nublado, e para o caractere: a, o programa deverá fornecer o
 seguinte resultado: o di* est* nubl*do.

 */

import java.util.Scanner;

public class ex14 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Frase: ");
        String frase = sc.nextLine();
        System.out.print("Caractere a substituir: ");
        char alvo = sc.nextLine().toLowerCase().charAt(0);

        StringBuilder sb = new StringBuilder();
        for (char c : frase.toCharArray()) {
            sb.append(Character.toLowerCase(c) == alvo ? '*' : c);
        }

        System.out.println("Resultado: " + sb);
    }
}
