//Italo Sampaio Hammes Pereira

/*

Crie um arquivo chamado AprovadoReprovadoRandom.java. Gere um número aleatório com
valores entre 0 e 10 (inclusos) e atribua a variável nota. O programa deve exibir a mensagem
REPROVADO quando a nota do aluno for menor do que 6 ou APROVADO caso contrário.

*/

public class AprovadoReprovadoRandom {
    public static void main(String[] args) {

        int var1 = (int)(Math.random() * (double)11.0F);
        System.out.println("Sua nota: " + var1);
        if (var1 < 6) {
            System.out.println("REPROVADO");
        } else {
            System.out.println("APROVADO");
        }

    }
}