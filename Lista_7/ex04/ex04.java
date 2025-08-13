//Italo Sampaio Hammes Pereira

/*

Declarar uma variável do tipo String com seu valor inicial igual a branco (“”) e a
 seguir atribuir os caracteres numéricos (0123456789), um-a-um, as primeiras dez
 posições da variável String. Imprimir o resultado.

 */

public class ex04 {
    public static void main(String[] args) {

        String numero = "";

        for (int i = 48 ; i <= 57 ; i++ ){
            numero += (char)i + " ";
        }

        System.out.println(numero);

    }
}
