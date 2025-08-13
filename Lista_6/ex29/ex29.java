//Italo Sampaio Hammes Pereira

/*

Escreva um programa em Java que imprima sequência 5:

1, 1 3 5 7 9
2, 2 4 6 8 10
3, 1 3 5 7 9
4, 2 4 6 8 10
5, 1 3 5 7 9
6, 2 4 6 8 10
7, 1 3 5 7 9
8, 2 4 6 8 10
9, 1 3 5 7 9
10, 2 4 6 8 10

 */

public class ex29 {
    public static void main(String[] args) {

        for ( int linha = 1; linha <= 10 ; linha++ ){

            System.out.print( linha + ", ");

            for( int coluna = 1 ; coluna <= 10 ;  coluna++ ){

                if ( linha % 2 == coluna % 2 ) {
                    System.out.print( coluna + " ");
                }

            }

            System.out.println();

        }

    }
}
