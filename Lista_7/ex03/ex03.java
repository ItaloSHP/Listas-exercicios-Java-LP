//Italo Sampaio Hammes Pereira

/*

 Declarar uma variável do tipo String com seu valor inicial igual a branco (“”) e a
 seguir atribuir as letras minúsculas do alfabeto (abcde...z), uma-a-uma, as primeiras
 vinte e seis posições da variável String. Imprimir o resultado.

 */

public class ex03 {
    public static void main(String[] args) {

        String letra = "";

        for (int i = 97 ; i <= 122 ; i++ ){
            letra += (char)i + " ";
        }

        System.out.println(letra);

    }
}