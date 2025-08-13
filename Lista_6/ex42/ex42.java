//Italo Sampaio Hammes Pereira

/*

Construa um programa para mostrar o fatorial dos números inteiros na
faixa de 1 a 10.

 */

public class ex42 {
    public static void main(String[] args) {
        for (int n = 1; n <= 10; n++) {
            long fatorial = 1;
            for (int i = 2; i <= n; i++) {
                fatorial *= i;
            }
            System.out.println(n + "! = " + fatorial);
        }
    }
}

