//Italo Sampaio Hammes Pereira

/*

Crie um arquivo chamado AprovadoReprovado.java. Solicite ao usuário que digite o valor para
a variável nota. O programa deve testar o valor digitado pelo usuário e caso não esteja na faixa de 0
até 10 (inclusos), exibir a mensagem VALOR INVALIDO e finalizer o programa. Caso o valor
digitado seja válido, exibir a mensagem REPROVADO quando a nota do aluno for menor do que 6
ou APROVADO caso contrário.

*/

import java.util.Scanner;

public class AprovadoReprovado {
    public static void main(String[] var0){

            Scanner var1 = new Scanner(System.in);
            System.out.print("Digite a nota (0 a 10): ");
            double var2 = var1.nextDouble();
            if (!(var2 < (double) 0.0F) && !(var2 > (double) 10.0F)) {
                if (var2 < (double) 6.0F) {
                    System.out.println("REPROVADO");
                } else {
                    System.out.println("APROVADO");
                }
                var1.close();
            } else {
                System.out.println("VALOR INVALIDO");
            }
        }
}
