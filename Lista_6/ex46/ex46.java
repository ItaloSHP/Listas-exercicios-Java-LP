//Italo Sampaio Hammes Pereira

/*

Solicite ao usuário um número e verifique se este número é primo ou não.

 */

import java.util.Scanner;

public class ex46 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        if (n < 2) {
            System.out.println("Nao primo");
            return;
        }
        boolean primo = true;
        for (int i = 2; i <= Math.sqrt(n); i++) {
            if (n % i == 0) {
                primo = false;
                break;
            }
        }
        System.out.println(primo ? "Primo" : "Nao primo");
    }
}

