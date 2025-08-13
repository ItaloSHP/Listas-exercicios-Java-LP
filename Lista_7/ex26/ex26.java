//Italo Sampaio Hammes Pereira

/*

Escreva um programa para gerar aleatoriamente uma String com 100 letras minúsculas. Apresentar, caso haja:

 - as letras do alfabeto que NÃO constam na sequência;
 - a maior sequência de letras repetidas;
 - a maior sequência de vogais;
 - a maior sequência alfabética.


 */

import java.security.SecureRandom;
import java.util.Arrays;

public class ex26 {
    private static final String ALFABETO = "abcdefghijklmnopqrstuvwxyz";
    private static final String VOGAIS = "aeiou";

    public static void main(String[] args) {
        SecureRandom rand = new SecureRandom();
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < 100; i++)
            sb.append((char) ('a' + rand.nextInt(26)));
        String s = sb.toString();
        System.out.println("String gerada:\n" + s + "\n");

        System.out.print("Letras ausentes: ");
        for (char c : ALFABETO.toCharArray())
            if (s.indexOf(c) == -1) System.out.print(c + " ");
        System.out.println();

        System.out.println("Maior sequencia de letras repetidas: " + maiorRun(s));

        System.out.println("Maior sequencia de vogais: " + maiorRunFiltrada(s, VOGAIS));

        System.out.println("Maior sequencia alfabética: " + maiorSequenciaAlfabetica(s));
    }

    private static String maiorRun(String s) {
        int bestLen = 1, bestPos = 0, len = 1;
        for (int i = 1; i < s.length(); i++) {
            if (s.charAt(i) == s.charAt(i - 1)) len++;
            else { len = 1; }
            if (len > bestLen) { bestLen = len; bestPos = i - len + 1; }
        }
        return s.substring(bestPos, bestPos + bestLen);
    }

    private static String maiorRunFiltrada(String s, String grupo) {
        int best = 0, len = 0;
        for (char c : s.toCharArray()) {
            if (grupo.indexOf(c) != -1) len++; else len = 0;
            best = Math.max(best, len);
        }
        char[] arr = new char[best];
        Arrays.fill(arr, grupo.charAt(0));
        return new String(arr) + " (" + best + ")";
    }

    private static String maiorSequenciaAlfabetica(String s) {
        int best = 1, len = 1, pos = 0;
        for (int i = 1; i < s.length(); i++) {
            if (s.charAt(i) == s.charAt(i - 1) + 1) len++;
            else len = 1;
            if (len > best) { best = len; pos = i - len + 1; }
        }
        return s.substring(pos, pos + best);
    }
}
