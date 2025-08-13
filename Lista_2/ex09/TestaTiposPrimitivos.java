//Italo Sampaio Hammes Pereira

/*

Crie um arquivo chamado TestaTiposPrimitivos.java. Implemente um programa em Java que
declare uma variável de cada um dos tipos primitivos da linguagem Java. Essas variáveis devem ser
inicializadas com valores adequados. Por fim, exiba os valores dessas variáveis na saída padrão.

*/

public class TestaTiposPrimitivos {
    public static void main (String[] args) {

        byte b = 100;
        short s = 3000;
        int i = 50000;
        long l = 123456789L;
        float f = 3.14f;
        double d = 3.14159265359;
        char c = 'A';
        boolean bool = true;

        System.out.println("Valor do byte: " + b);
        System.out.println("Valor do short: " + s);
        System.out.println("Valor do int: " + i);
        System.out.println("Valor do long: " + l);
        System.out.println("Valor do float: " + f);
        System.out.println("Valor do double: " + d);
        System.out.println("Valor do char: " + c);
        System.out.println("Valor do boolean: " + bool);

    }
}
