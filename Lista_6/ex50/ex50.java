//Italo Sampaio Hammes Pereira

/*

Solicite ao usuário o termo inicial e a quantidade de termos da sequência de
números primos e imprima o resultado.

 */

import java.util.Scanner;

public class ex50 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int inicio = sc.nextInt();
        int termos = sc.nextInt();
        int cont = 0;
        int n = inicio;
        while (cont < termos) {
            boolean primo = true;
            if (n < 2) {
                n++;
                continue;
            }
            for (int i = 2; i <= Math.sqrt(n); i++) {
                if (n % i == 0) {
                    primo = false;
                    break;
                }
            }
            if (primo) {
                System.out.println(n);
                cont++;
            }
            n++;
        }
    }
}

