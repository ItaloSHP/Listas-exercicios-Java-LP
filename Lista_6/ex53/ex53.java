//Italo Sampaio Hammes Pereira

/*

 Imprima os números da sequência de Fibonacci que estão presentes na faixa de 1
até 250.

 */

public class ex53 {
    public static void main(String[] args) {
        int a = 0, b = 1;
        while (a <= 250) {
            if (a >= 1) {
                System.out.println(a);
            }
            int temp = a + b;
            a = b;
            b = temp;
        }
    }
}

