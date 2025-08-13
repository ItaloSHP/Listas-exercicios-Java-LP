//Italo Sampaio Hammes Pereira

/*

 Solicite ao usuário a quantidade de termos da sequência de números perfeitos e
imprima o resultado. (Atenção! Este processamento pode demorar MUITO)

 */

import java.util.Scanner;

public class ex57 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int termos = sc.nextInt();
        int encontrados = 0;
        int n = 2;
        while (encontrados < termos) {
            int soma = 0;
            for (int i = 1; i < n; i++) {
                if (n % i == 0) {
                    soma += i;
                }
            }
            if (soma == n) {
                System.out.println(n);
                encontrados++;
            }
            n++;
        }
    }
}

