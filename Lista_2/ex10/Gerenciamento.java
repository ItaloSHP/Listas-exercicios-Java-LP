//Italo Sampaio Hammes Pereira

/*

Considere um sistema de gerenciamento de mercadorias de uma loja. Implemente um programa
que declare variáveis para representar os seguintes dados: número do pedido, código do produto,
quantidade e valor total da compra. Inicialize essas variáveis com valores apropriados. Por fim,
exiba os valores armazenados.

*/

public class Gerenciamento {
    public static void main (String[] args) {

        int numeroDoPedido = 12345,
                codigoDoProduto = 9876,
                quantidade = 3;
        double valorTotal = 259.5;

        System.out.println("Numero do Pedido: " + numeroDoPedido);
        System.out.println("Codigo do Produto: " + codigoDoProduto);
        System.out.println("Quantidade de produtos: " + quantidade);
        System.out.printf("Valor Total da Compra: R$ %.2f\n", valorTotal);

    }
}
