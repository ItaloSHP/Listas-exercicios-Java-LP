//Italo Sampaio Hammes Pereira

/*

Crie um arquivo chamado VerificaValorProdutoRandom.java. Gere dois números aleatórios
entre 1 e 1000 (inclusos), atribuindo as variáveis precoProduto1 e precoProduto2. O programa deve
exibir a mensagem O produto 1 é o mais barato quando o preço do primeiro produto for menor.
Caso contrário, se o preço do segundo produto for menor, a mensagem O produto 2 é o mais barato
deve ser exibida. Caso contrário, a mensagem Os preços dos dois produtos são iguais é que deve ser
exibida.

*/

public class VerificaValorProdutoRandom {
    public static void main(String[] args) {

        double var1 = Math.random() * (double)1000.0F + (double)1.0F;
        double var3 = Math.random() * (double)1000.0F + (double)1.0F;
        System.out.printf("Preco do produto 1: %.2f%n", var1);
        System.out.printf("Preco do produto 2: %.2f%n", var3);
        if (var1 == var3) {
            System.out.println("Os precos dos dois produtos sao iguais");
        } else {
            if (var1 < var3) {
                System.out.println("O produto 1 e o mais barato");
            } else {
                System.out.println("O produto 2 e o mais barato");
            }
        }
    }
}
