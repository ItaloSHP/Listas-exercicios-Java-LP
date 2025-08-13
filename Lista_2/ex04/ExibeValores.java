//Italo Sampaio Hammes Pereira

/*

Crie um arquivo chamado ExibeValores.java. Implemente um programa em Java que armazene
em variáveis os valores 19, 1571, 100000, 2147483648, 3.14, 3.141592653589793, true e 'K'.
Utilize sempre o tipo primitivo adequado que ocupe o menor espaço possível. Defina os nomes que
achar mais apropriado para essas variáveis. Por fim, exiba os valores dessas variáveis na saída
padrão.

*/

public class ExibeValores {

    public static void main (String[] args) {

        byte idade = 19;
        short senha = 1571;
        int extrato = 100000;


        long chavePix = 2147483648L;

        float piAprox = 3.14f;
        double piPrec = 3.141592653589793;

        boolean ativo = true;

        char inicial = 'K';

        System.out.println("Idade: " + idade);
        System.out.println("Senha: " + senha);
        System.out.println("Extrato: " + extrato);
        System.out.println("Chave PIX: " + chavePix);
        System.out.println("Pi aproximado (float): " + piAprox);
        System.out.println("Pi com precisão (double): " + piPrec);
        System.out.println("Está ativo? " + ativo);
        System.out.println("Inicial: " + inicial);

    }
}