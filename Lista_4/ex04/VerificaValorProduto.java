//Italo Sampaio Hammes Pereira

/*

Crie um arquivo chamado VerificaValorProduto.java. Solicite ao usuário que digite os valores
para as variáveis precoProduto1 e precoProduto2. O programa deve testar o valor digitado pelo
usuário, para as duas variáveis e caso não estejam na faixa de 1 até 1000 (inclusos), exibir a
mensagem VALOR INVALIDO e finalizer o programa. Caso os valores digitados sejam válidos,
exibir a mensagem O produto 1 é o mais barato quando o preço do primeiro produto for menor.
Caso contrário, se o preço do segundo produto for menor, a mensagem O produto 2 é o mais barato
deve ser exibida. Caso contrário, a mensagem Os preços dos dois produtos são iguais é que deve ser
exibida.

*/

import java.util.Scanner;

public class VerificaValorProduto {
    public static void main(String[] args) {

        Scanner var1 = new Scanner(System.in);
        System.out.print("Digite o preço do Produto 1 (entre 1 e 1000): ");
        double var2 = var1.nextDouble();
        System.out.print("Digite o preço do Produto 2 (entre 1 e 1000): ");
        double var4 = var1.nextDouble();
        if (!(var2 < (double)1.0F) && !(var2 > (double)1000.0F) && !(var4 < (double)1.0F) && !(var4 > (double)1000.0F)) {
            if (var2 < var4) {
                System.out.println("O produto 1 é o mais barato");
            } else if (var4 < var2) {
                System.out.println("O produto 2 é o mais barato");
            } else {
                System.out.println("Os preços dos dois produtos são iguais");
            }

            var1.close();
        } else {
            System.out.println("VALOR INVALIDO");
            var1.close();
        }

    }
}
