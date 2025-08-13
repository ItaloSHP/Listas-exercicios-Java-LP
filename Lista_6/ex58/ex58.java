//Italo Sampaio Hammes Pereira

/*

 Solicite ao usuário os dois primeiros termos da sequência de Ricci e gere os 10
próximos termos.

 */

import java.util.Scanner;

public class ex58 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int a = sc.nextInt();
        int b = sc.nextInt();
        System.out.println(a);
        System.out.println(b);
        for (int i = 0; i < 10; i++) {
            int c = a + b;
            System.out.println(c);
            a = b;
            b = c;
        }
    }
}

