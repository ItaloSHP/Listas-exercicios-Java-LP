//Italo Sampaio Hammes Pereira

/*

Solicite ao usuário a quantidade de termos da sequência de Fibonacci e imprima
o resultado.

 */

import java.util.Scanner;

public class ex51 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int termos = sc.nextInt();
        int a = 0, b = 1;
        for (int i = 0; i < termos; i++) {
            System.out.println(a);
            int temp = a + b;
            a = b;
            b = temp;
        }
    }
}

