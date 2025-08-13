//Italo Sampaio Hammes Pereira

/*

Escreva um programa em Java que calcule e escreva a média aritmética dos números inteiros entre 15
(inclusive) e 100 (inclusive).

 */

public class ex16 {
    public static void main(String[] args) {

        int valorInicial = 15, valorFinal = 100, total = 0;
        double media;

        for (int numero = valorInicial; numero <= valorFinal; numero++){
            total += numero;
        }


        media = (double) total / (valorFinal - valorInicial + 1);

        System.out.println(media);

    }
}
