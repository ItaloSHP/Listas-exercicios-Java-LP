//Italo Sampaio Hammes Pereira

/*

Crie um arquivo chamado Saudacao.java. Implemente um programa em Java que declare uma
variável chamada hora. Essa variável deve armazenar a hora do dia. Esse programa deve exibir a
mensagem Zzzzz se a hora estiver no intervalo [0, 6], Bom dia se a hora estiver no intervalo [7, 11],
Boa tarde se a hora estiver no intervalo [12, 17] ou Boa noite se a hora estiver no intervalo [18, 23].
Dê a opção do usuário informar a hora manualmente ou gerar a hora aleatoriamente, sempre
fazendo todas as validações necessárias.

*/

import java.util.Scanner;

public class Saudacao {
    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);
        int hora = -1;

        System.out.println("Escolha uma opção:");
        System.out.println("1 - Informar a hora manualmente");
        System.out.println("2 - Gerar hora aleatoriamente");

        int escolha = scanner.nextInt();

        if (escolha == 1) {
            System.out.print("Digite a hora (0 a 23): ");
            hora = scanner.nextInt();

            if (hora < 0 || hora > 23) {
                System.out.println("Hora inválida. Deve estar entre 0 e 23.");
                scanner.close();
                return;
            }
        } else if (escolha == 2) {
            hora = (int)(Math.random() * 24);
            System.out.println("Hora gerada aleatoriamente: " + hora);
        } else {
            System.out.println("Opção inválida.");
            scanner.close();
            return;
        }

        if (hora >= 0 && hora <= 6) {
            System.out.println("Zzzzz");
        } else if (hora >= 7 && hora <= 11) {
            System.out.println("Bom dia");
        } else if (hora >= 12 && hora <= 17) {
            System.out.println("Boa tarde");
        } else if (hora >= 18 && hora <= 23) {
            System.out.println("Boa noite");
        }

        scanner.close();

    }
}
