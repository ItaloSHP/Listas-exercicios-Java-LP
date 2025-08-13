//Italo Sampaio Hammes Pereira

/*

 Escreva um programa que apresente um menu com 3 opções:

 1 – Criptografar
 2 – Descriptografar
 3 – Sair

Caso o usuário digite uma opção inválida, uma mensagem de erro deve ser apresentada e
novamente, solicitado uma estrada.

Se selecionado a opção 1, criptografar, solicitar a entrada do texto plano e como saída,
exibir o resultado do Zenit Polar e retornar ao menu principal.

Se selecionado a opção 2, descriptografar, solicitar a mensagem cifrada com Zenit Polar e
como saída, apresentar a mensagem original e retornar ao menu principal.

Por último, se selecionado a opção 3, finalizar o programa.

ROT-13 (ou rot13, rot-13, Rot13, etc) é o nome que se costuma usar para um procedimento
simples mas eficaz para garantir que textos eletrônicos não sejam lidos por distração ou
acidente. ROT-13 vem do inglês, ROTate by 13 places, "ROTacionar 13 posições".

Especificamente, a cifra ROT-13 tem se mostrado útil principalmente para proteger endereços
de correio eletrônico (evitando SPAM, o envio de mensagens não solicitadas) e para "proteger"
mensagens que o remetente pode preferir não.

Como era de se esperar, o ROT-13 é usado principalmente em grupos de discussão (como na
usenet) e em listas de discussão como as dos Yahoo.

Um detalhe importante: não há qualquer diferença entre o procedimento para codificar um
texto em ROT-13 e o procedimento para decodificá-lo; simplesmente aplicamos o mesmo
procedimento uma segunda vez.

 */

import java.util.Scanner;

public class ex29 {
    private static final String Z = "ZENITzenit";
    private static final String P = "POLARpolar";

    private static char troca(char c) {
        int idx = Z.indexOf(c);
        if (idx != -1) return P.charAt(idx);
        idx = P.indexOf(c);
        return idx != -1 ? Z.charAt(idx) : c;
    }

    private static String converte(String txt) {
        StringBuilder sb = new StringBuilder();
        for (char c : txt.toCharArray()) sb.append(troca(c));
        return sb.toString();
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        while (true) {
            System.out.print("\n1‑Criptografar  2‑Descriptografar  3‑Sair: ");
            String op = sc.nextLine();
            if ("3".equals(op)) break;
            if (!op.equals("1") && !op.equals("2")) { System.out.println("Opcao invalida!"); continue; }

            System.out.print("Texto: ");
            String entrada = sc.nextLine();
            String saida = converte(entrada);
            System.out.println("Resultado: " + saida);
        }
    }
}
