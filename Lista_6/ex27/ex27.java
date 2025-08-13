//Italo Sampaio Hammes Pereira

/*

Escreva um programa em Java que imprima sequência 3:

1, 1 2 3 4 5 6 7 8 9 10
2, 1 2 3 4 5 6 7 8 9
3, 1 2 3 4 5 6 7 8
4, 1 2 3 4 5 6 7
5, 1 2 3 4 5 6
6, 1 2 3 4 5
7, 1 2 3 4
8, 1 2 3
9, 1 2
10, 1

 */

public class ex27 {
    public static void main(String[] args) {

        for ( int linha = 1; linha <= 10 ; linha++ ){

            System.out.print( linha + ", ");

            for( int coluna = 1 ; coluna <= 11 - linha ;  coluna++ ){

                System.out.print( coluna + " " );

            }

            System.out.println();

        }

    }
}
