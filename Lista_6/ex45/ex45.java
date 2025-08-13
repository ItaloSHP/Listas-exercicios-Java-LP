//Italo Sampaio Hammes Pereira

/*

Solicite ao usuário a quantidade de termos da sequência de fatoriais e imprima a
sequência do final para o início.

 */

import java.util.Scanner;

public class ex45 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int termos = sc.nextInt();
        long[] fatoriais = new long[termos];
        for (int n = 1; n <= termos; n++) {
            long fatorial = 1;
            for (int i = 2; i <= n; i++) {
                fatorial *= i;
            }
            fatoriais[n-1] = fatorial;
        }
        for (int i = termos - 1; i >= 0; i--) {
            System.out.println(fatoriais[i]);
        }
    }
}

