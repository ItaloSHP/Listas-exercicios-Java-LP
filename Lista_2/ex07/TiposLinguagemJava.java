//Italo Sampaio Hammes Pereira

/*

Indique os tipos da linguagem Java que aceitam cada valor da lista abaixo.

a. "Bom dia"
b. 3
c. 235.13
d. true
e. -135
f. 256.23F
g. 'A'
h. 6463275245745L 

Obs: faça os testes necessários com um programa escrito em Java para identificar os tipos.


*/

public class TiposLinguagemJava {
    public static void main (String[] args) {

        String a = "Bom dia";
        System.out.println("a (String): " + a);

        int b = 3;
        System.out.println("b (int): " + b);

        double c = 235.13;
        System.out.println("c (double): " + c);

        boolean d = true;
        System.out.println("d (boolean): " + d);

        int e = -135;
        System.out.println("e (int): " + e);

        float f = 256.23F;
        System.out.println("f (float): " + f);

        char g = 'A';
        System.out.println("g (char): " + g);

        long h = 6463275245745L;
        System.out.println("h (long): " + h);

    }
}
