//Italo Sampaio Hammes Pereira

/*

Escreva um programa em Java que imprima a tabuada do 1 ao 10, para os números de 0 a 10.

 */

public class ex24 {
    public static void main(String[] args) {

        for (int i = 1; i <= 10; i++) {
            System.out.println("Tabuada do " + i + ":");
            for (int j = 0; j <= 10; j++) {
                System.out.println(i + " x " + j + " = " + (i * j));
            }
            System.out.println();
        }

    }
}
