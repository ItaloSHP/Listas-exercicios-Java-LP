//Italo Sampaio Hammes Pereira

/*

Solicite ao usuário 7 números inteiros e para cada leitura informar o fatorial
desse número.

 */

import java.util.Scanner;

public class ex43 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        for (int j = 0; j < 7; j++) {
            int n = sc.nextInt();
            long fatorial = 1;
            for (int i = 2; i <= n; i++) {
                fatorial *= i;
            }
            System.out.println(fatorial);
        }
    }
}

