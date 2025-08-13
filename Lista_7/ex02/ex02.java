//Italo Sampaio Hammes Pereira

/*

Declarar uma variável do tipo String com seu valor inicial igual a branco (“”) e a
 seguir atribuir as letras maiúsculas do alfabeto (ABCDE...Z), uma-a-uma, as primeiras
 vinte e seis posições da variável String. Imprimir o resultado.

 */

public class ex02 {
    public static void main(String[] args) {

        for (int letra = 65 ; letra <= 90 ; letra++) {

            System.out.println ((char)letra);

        }

    }
}