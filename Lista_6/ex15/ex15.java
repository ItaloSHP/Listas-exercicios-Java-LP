//Italo Sampaio Hammes Pereira

/*

O mesmo exercício anterior, mas agora, considere que o segundo valor lido poderá ser maior ou menor
que o primeiro valor lido, ou seja, deve-se testá-los.

 */

import java.util.Scanner;

public class ex15 {
    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        int valor1 = 0, valor2 = 0;
        int total = 0;

        System.out.print("Digite um valor: ");
        valor1 = scanner.nextInt();
        System.out.print("Digite outro valor: ");
        valor2 = scanner.nextInt();

        if (valor1 < valor2){
            while (valor1 <= valor2){

                total += valor1++;
            }
        }else {
            while (valor1 >= valor2){

                total += valor1--;
            }
        }

        System.out.println(total);

    }
}
