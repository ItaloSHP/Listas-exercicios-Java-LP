//Italo Sampaio Hammes Pereira

/*

Escreva um programa em Java que imprima sequência 6:

1, 1
2, 2 4
3, 1 3 5
4, 2 4 6 8
5, 1 3 5 7 9
6, 2 4 6 8 10 12
7, 1 3 5 7 9 11 13
8, 2 4 6 8 10 12 14 16
9, 1 3 5 7 9 11 13 15 17
10, 2 4 6 8 10 12 14 16 18 20

 */

public class ex30 {
    public static void main(String[] args) {

        for ( int linha = 1; linha <= 10 ; linha++ ){

            System.out.print( linha + ", ");

            for( int coluna = 1, contador = 1 ; contador <= linha ;  coluna++ ){

                if ( linha % 2 == coluna % 2 ) {
                    System.out.print( coluna + " ");
                    contador++;
                }

            }

            System.out.println();

        }

    }
}
