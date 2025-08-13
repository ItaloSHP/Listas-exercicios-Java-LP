//Italo Sampaio Hammes Pereira

/*

 Imprima somente os números primos existentes na faixa de um 1 até 100.

 */

public class ex47 {
    public static void main(String[] args) {
        for (int n = 2; n <= 100; n++) {
            boolean primo = true;
            for (int i = 2; i <= Math.sqrt(n); i++) {
                if (n % i == 0) {
                    primo = false;
                    break;
                }
            }
            if (primo) {
                System.out.println(n);
            }
        }
    }
}

