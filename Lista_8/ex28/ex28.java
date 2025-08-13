//Italo Sampaio Hammes Pereira

/*

Melhore o exercício anterior, implementando a possibilidade de ocorrer
 mais de uma vez o vetor AI dentro do vetor AH. Mostre todas as ocorrências
 com as devidas posições iniciais.

 */

import java.util.ArrayList;
import java.util.Scanner;

public class ex28 {
    public static void main(String[] args) {
        Scanner s = new Scanner(System.in);
        int m = s.nextInt();
        ArrayList<Integer> ah = new ArrayList<>();
        for (int i = 0; i < m; i++) ah.add(s.nextInt());
        int n = s.nextInt();
        ArrayList<Integer> ai = new ArrayList<>();
        for (int i = 0; i < n; i++) ai.add(s.nextInt());
        boolean ok = false;
        for (int i = 0; i <= m - n; i++) {
            boolean eq = true;
            for (int j = 0; j < n; j++) if (!ah.get(i + j).equals(ai.get(j))) { eq = false; break; }
            if (eq) { System.out.print(i + " "); ok = true; }
        }
        if (!ok) System.out.println("erro");
    }
}
