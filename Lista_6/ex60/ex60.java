//Italo Sampaio Hammes Pereira

/*

Solicite ao usuário os dois primeiros termos da sequência de Ricci e depois
solicite a número e verifique se o número informado pertence a sequência de
Ricci ou não.

 */

import java.util.Scanner;

public class ex60 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int a = sc.nextInt();
        int b = sc.nextInt();
        int alvo = sc.nextInt();
        if (alvo == a || alvo == b) {
            System.out.println("Pertence");
            return;
        }
        while (b <= alvo) {
            int c = a + b;
            if (c == alvo) {
                System.out.println("Pertence");
                return;
            }
            a = b;
            b = c;
        }
        System.out.println("Nao pertence");
    }
}


