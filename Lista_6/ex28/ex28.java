//Italo Sampaio Hammes Pereira

/*

Escreva um programa em Java que imprima sequência 4:

1, 2 3 4 5 6 7 8 9 10
2, 3 4 5 6 7 8 9 10
3, 4 5 6 7 8 9 10
4, 5 6 7 8 9 10
5, 6 7 8 9 10
6, 7 8 9 10
7, 8 9 10
8, 9 10
9, 10
10,

 */

public class ex28 {
    public static void main(String[] args) {

        for ( int linha = 1; linha <= 10 ; linha++ ){

            System.out.print( linha + ", ");

            for( int coluna = linha + 1 ; coluna <= 10 ;  coluna++ ){

                System.out.print( coluna + " " );

            }

            System.out.println();

        }

    }
}
