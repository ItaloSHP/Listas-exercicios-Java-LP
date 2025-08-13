//Italo Sampaio Hammes Pereira

/*

 Solicite ao usuário os dois primeiros termos da sequência de Ricci e depois
solicite a quantidade de termos que ele deseja gerar. Imprimir o resultado.

 */

import java.util.Scanner;

public class ex59 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int a = sc.nextInt();
        int b = sc.nextInt();
        int termos = sc.nextInt();
        if (termos > 0) System.out.println(a);
        if (termos > 1) System.out.println(b);
        for (int i = 2; i < termos; i++) {
            int c = a + b;
            System.out.println(c);
            a = b;
            b = c;
        }
    }
}

