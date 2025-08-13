//Italo Sampaio Hammes Pereira

/*

Escreva um programa em Java que calcule e imprima a tabuada do 8 (1 a 10).

 */

public class ex06 {
    public static void main(String[] args) {

        int numero   = 8,
            tabuada  = 0,
            contador = 0;

        while (contador <= 10) {

            tabuada = numero * contador;

            System.out.println(numero + " x " + contador + " = " + tabuada);

            contador ++;

        }

    }
}
