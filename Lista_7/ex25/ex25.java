//Italo Sampaio Hammes Pereira

/*

Escreva um programa validador de senhas. A regra para a criação de uma senha forte é
 que a senha deve ser de tamanho mínimo 10. A senha deve conter letras maiúsculas, letras
 minúsculas, números e caracteres especiais/símbolos (!@#$%&*()+). Outra regra, deve ter
 pelo menos 3 caracteres (maiúsculo ou minúsculo), pelo menos 3 números e pelo menos 2
 símbolos. O programa deve solicitar uma senha forte ao usuário até ele conseguir uma senha
 que respeite esses critérios. Após cada senha digitada, apresentar as regras e se a senha
 passou pelos quesitos ou não.

 Ex:

 Senha: senha123

 Regras
 Tamanho 10:  8 (x)
 Letras 3:    5 (ok)
 Números 3:   3 (ok)
 Símbolos 2:  2 (x)

 Senha reprovada! Tente novamente.

 Senha: Bgp2Ip4*@1

 Regras
 Tamanho 10: 10 (ok)
 Letras 3:    5 (ok)
 Números 3:   3 (ok)
 Símbolos 2:  2 (ok)

 Senha aprovada! Parabéns!

 */

import java.util.Scanner;

public class ex25 {
    private static final String SIMBOLOS = "!@#$%&*()+";

    private static boolean valida(String s) {
        int letras = 0, nums = 0, sym = 0;
        for (char c : s.toCharArray()) {
            if (Character.isLetter(c)) letras++;
            else if (Character.isDigit(c)) nums++;
            else if (SIMBOLOS.indexOf(c) != -1) sym++;
        }
        boolean ok = s.length() >= 10 && letras >= 3 && nums >= 3 && sym >= 2;
        System.out.printf("Tamanho 10: %d (%s)%n", s.length(),  s.length() >= 10? "ok":"x");
        System.out.printf("Letras 3: %d (%s)%n",   letras, letras >= 3? "ok":"x");
        System.out.printf("Numeros 3: %d (%s)%n",  nums,   nums >= 3? "ok":"x");
        System.out.printf("Simbolos 2: %d (%s)%n", sym,    sym >= 2? "ok":"x");
        return ok;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        while (true) {
            System.out.print("Senha: ");
            String senha = sc.nextLine();
            if (valida(senha)) {
                System.out.println("Senha aprovada! Parabens!");
                break;
            } else {
                System.out.println("Senha reprovada! Tente novamente.\n");
            }
        }
    }
}
