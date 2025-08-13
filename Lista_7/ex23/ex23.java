//Italo Sampaio Hammes Pereira

/*

Elabore um programa para obter o nome completo de uma pessoa e a seguir forneça o
 sobrenome do nome completo informado. Por exemplo, para o nome completo: Omero
 Francisco Bertol, o programa deverá fornecer como resultado: Bertol.

 */

import java.util.Scanner;

public class ex23 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Nome completo: ");
        String nome = sc.nextLine().trim();

        String[] partes = nome.split("\\s+");
        String sobrenome = partes[partes.length - 1];

        System.out.println("Sobrenome: " + sobrenome);
    }
}
