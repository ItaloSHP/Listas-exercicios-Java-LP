//Italo Sampaio Hammes Pereira

/*

Solicite ao usuário a quantidade de termos da sequência de números primos
e imprima a sequência do final para o início.

 */

import java.util.Scanner;

public class ex49 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int termos = sc.nextInt();
        int[] primos = new int[termos];
        int cont = 0;
        int n = 2;
        while (cont < termos) {
            boolean primo = true;
            for (int i = 2; i <= Math.sqrt(n); i++) {
                if (n % i == 0) {
                    primo = false;
                    break;
                }
            }
            if (primo) {
                primos[cont] = n;
                cont++;
            }
            n++;
        }
        for (int i = termos - 1; i >= 0; i--) {
            System.out.println(primos[i]);
        }
    }
}

