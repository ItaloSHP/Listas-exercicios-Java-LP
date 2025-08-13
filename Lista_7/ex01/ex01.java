//Italo Sampaio Hammes Pereira

/*

Exibir na tela os caracteres da tabela de códigos ASCII (American Standard Code for
 Information Interchange).

*/

public class ex01 {
    public static void main(String[] args) {

        for (int tabela = 0 ; tabela <= 255 ; tabela++) {

            System.out.println ("O caracter " + tabela + " da tabela de ASCII: " + (char)tabela);

        }

    }
}