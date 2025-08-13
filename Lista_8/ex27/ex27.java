//Italo Sampaio Hammes Pereira

/*

Escreva um programa para ler um vetor AH de dimensão definida e com
 elementos fornecidos pelo usuário (>=25). Criar outro vetor AI (2 <= N <= 5)
 posições e gerar os elementos. Verificar se o vetor AI está contido no vetor AH. Caso
 não esteja contido dar mensagem de erro. Caso esteja, informar a posição inicial no
 vetor AH.

 */

import java.util.ArrayList;
import java.util.Scanner;

public class ex27 {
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
            if (eq) { System.out.println(i); ok = true; break; }
        }
        if (!ok) System.out.println("erro");
    }
}
