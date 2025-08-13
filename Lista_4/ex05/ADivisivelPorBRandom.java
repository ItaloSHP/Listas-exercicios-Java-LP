//Italo Sampaio Hammes Pereira

/*

Crie um arquivo chamado ADivisivelPorBRandom.java. Implemente um programa em Java que
guarde dois valores numéricos inteiros: a e b, gerados aleatoriamente, sendo a de 0 até 1000
(inclusos) e b de 0 a 20 (inclusos). Exiba na saída padrão a mensagem É divisível quando a for
divisível por b ou a mensagem Não é divisível, caso contrário.

*/

public class ADivisivelPorBRandom {
    public static void main(String[] args) {

        int var1 = (int)(Math.random() * (double)1001.0F);
        int var2 = (int)(Math.random() * (double)21.0F);
        System.out.println("Valor de a: " + var1);
        System.out.println("Valor de b: " + var2);
        if (var2 == 0) {
            System.out.println("Não é possível dividir por zero");
        } else if (var1 % var2 == 0) {
            System.out.println("É divisível");
        } else {
            System.out.println("Não é divisível");
        }

    }
}
