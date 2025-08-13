//Italo Sampaio Hammes Pereira

/*

Solicite ao usuário um número e mostre o fatorial do número informado.

 */

import java.util.Scanner;

public class ex41 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        long fatorial = 1;
        for (int i = 2; i <= n; i++) {
            fatorial *= i;
        }
        System.out.println("Falorial de " + n + ": " + fatorial);
    }
}

