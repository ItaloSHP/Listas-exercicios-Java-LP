//Italo Sampaio Hammes Pereira

/*

Imprima os números perfeitos na faixa de 1 a 900.

 */

public class ex56 {
    public static void main(String[] args) {
        for (int n = 1; n <= 900; n++) {
            int soma = 0;
            for (int i = 1; i < n; i++) {
                if (n % i == 0) {
                    soma += i;
                }
            }
            if (soma == n) {
                System.out.println(n);
            }
        }
    }
}

