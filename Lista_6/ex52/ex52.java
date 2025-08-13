//Italo Sampaio Hammes Pereira

/*

 Solicite um número inteiro ao usuário e informe se ele pertence a sequência
de Fibonacci ou não.

 */

import java.util.Scanner;

public class ex52 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int num = sc.nextInt();
        int a = 0, b = 1;
        boolean pertence = false;
        while (a <= num) {
            if (a == num) {
                pertence = true;
                break;
            }
            int temp = a + b;
            a = b;
            b = temp;
        }
        System.out.println(pertence ? "Pertence" : "Nao pertence");
    }
}

