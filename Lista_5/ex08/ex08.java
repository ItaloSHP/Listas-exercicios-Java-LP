//Italo Sampaio Hammes Pereira

/*

Escreva um programa em Java para ler a hora de início e a hora de fim de um jogo de
Xadrez (considere apenas horas inteiras, sem os minutos) e calcule a duração do jogo em
horas, sabendo-se que o tempo máximo de duração do jogo é de 24 horas e que o jogo pode
iniciar em um dia e terminar no dia seguinte.

 */

import java.util.Scanner;

public class ex08 {
    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        System.out.print("Digite a hora de inicio do jogo (0 a 23): ");
        int horaInicio = scanner.nextInt();

        System.out.print("Digite a hora de fim do jogo (0 a 23): ");
        int horaFim = scanner.nextInt();

        int duracao;

        if (horaInicio < horaFim) {
            duracao = horaFim - horaInicio;
        } else {
            duracao = (24 - horaInicio) + horaFim;
        }

        System.out.println("A duracao do jogo foi de " + duracao + " hora(s).");

        scanner.close();

    }
}
