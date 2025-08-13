//Italo Sampaio Hammes Pereira

/*

Solicite um número inteiro ao usuário e informe se o número é perfeito ou não.

 */

import java.util.Scanner;

public class ex55 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int soma = 0;
        for (int i = 1; i < n; i++) {
            if (n % i == 0) {
                soma += i;
            }
        }
        System.out.println(soma == n ? "Perfeito" : "Nao perfeito");
    }
}

