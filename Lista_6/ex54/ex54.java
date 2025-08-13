//Italo Sampaio Hammes Pereira

/*

Solicite ao usuário o termo inicial e o termo final da sequência de Fibonacci
(intervalo fechado) e imprima o resultado.
Ex:
Sequência de Fibonacci → 0, 1, 1, 2, 3, 5, 8, 13, 21, 34, 55, 89, …
Termo inicial → 4
Termo final → 8
Saída → 2, 3, 5, 8, 13

 */

import java.util.Scanner;

public class ex54 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int inicio = sc.nextInt();
        int fim = sc.nextInt();
        int a = 0, b = 1;
        while (a <= fim) {
            if (a >= inicio) {
                System.out.println(a);
            }
            int temp = a + b;
            a = b;
            b = temp;
        }
    }
}

