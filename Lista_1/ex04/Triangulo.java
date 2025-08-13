//Italo Sampaio Hammes Pereira

/*

Crie um arquivo chamado Triangulo.java. Implemente um programa que exiba na saída padrão
um triângulo de asteriscos semelhante ao mostrado a seguir. Não utilize sequências de escape para
desenvolver esse programa.

*
**
***
****
*****

*/

public class Triangulo {

    public static void main (String[] args) {

        int n = 5;

        for (int i = 1; i <= n; i++) {
            for (int j = 1; j <= i; j++) {
                System.out.print("*");
            }
            System.out.println();
        }
    }
}