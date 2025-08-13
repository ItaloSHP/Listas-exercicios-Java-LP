//Italo Sampaio Hammes Pereira

/*

Solicite ao usuário a quantidade de termos da sequência de fatoriais e
imprima o resultado.

 */

import java.util.Scanner;

public class ex44 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int termos = sc.nextInt();
        for (int n = 1; n <= termos; n++) {
            long fatorial = 1;
            for (int i = 2; i <= n; i++) {
                fatorial *= i;
            }
            System.out.println(fatorial);
        }

    }
}

