//Italo Sampaio Hammes Pereira

/*

Escreva um programa que leia uma String e “dobre” ela ao meio concatenado seus caracteres.

 Ex:

 Entrada: Macaco Caco quer banana (tamanho ímpar)
 Saída: Maancaancaob rCeaucqo

 Entrada: Batatinha quando nasce (tamanho par)
 Saída: Beactsaatniondhnaa uq

 Criptografia (em grego: kryptós, "escondido", e gráphein, "escrita") é o estudo dos princípios
 e técnicas pelas quais a informação pode ser transformada da sua forma original para outra
 ilegível, de forma que possa ser conhecida apenas por seu destinatário (detentor da "chave
 secreta"), o que a torna difícil de ser lida por alguém não autorizado. Assim sendo, só o
 receptor da mensagem pode ler a informação com facilidade. É um ramo da Matemática, parte
 da Criptologia. Há dois tipos de chaves criptográficas: chaves simétricas (criptografia de chave
 única) e chaves assimétricas (criptografia de chave pública).

 Uma informação não-cifrada que é enviada de uma pessoa (ou organização) para outra é
 chamada de "texto claro" (plaintext). Cifragem é o processo de conversão de um texto claro
 para um código cifrado e decifragem é o processo contrário, de recuperar o texto original a
 partir de um texto cifrado. De fato, o estudo da criptografia cobre bem mais do que apenas
 cifragem e decifragem. É um ramo especializado da teoria da informação com muitas
 contribuições de outros campos da matemática e do conhecimento, incluindo autores como
 Maquiavel, Sun Tzu e Karl von Clausewitz. A criptografia moderna é basicamente formada pelo
 estudo dos algoritmos criptográficos que podem ser implementados em computadores.

 Zenit Polar é um sistema simples de criptografia, que consiste na substituição das letras de
 uma palavra pela sua correspondente no nome ZENIT POLAR.

 1. O Z substitui o P e vice e versa.
 2. O E substitui o O e vice e versa.
 3. O N substitui o L e vice e versa.
 4. O I substitui o A e vice e versa.
 5. O T substitui o R e vice e versa.

 Sendo assim, as seguintes frases:

 "Uma leve justiça leva a varias compreensoes" Anonimous
 "Todo mundo age nao apenas por compulsao externa, mas tambem por necessidade intima"
Albert Einstein
 "Se for para o bem da Nação e felicidade geral, diga ao povo que fico" Dom Pedro I

 Ficariam assim:
 "Umi novo jusraçi novi i vitais cemztoolseos" ILeLame
 "Rede mulde igo lie izolis zet cemzunsie oxrotli, mis rimbom zet locossadido alrami" Inbotr Oalsroal
 "So fet ziti e bom di Licie o fonacadido gotin, dagi ie zeve quo face" Dem Zodte A

 As demais letras, que não compõem tais palavras, permanecem inalteradas, e ignoram-se os acentos.

 De tão simples, era usado nas escolas pelos alunos para passarem bilhetes ou escreverem em
 código, sem que os adultos descobrissem.

 */

import java.util.Scanner;

public class ex28 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Entrada: ");
        String s = sc.nextLine();
        StringBuilder sb = new StringBuilder();

        for (int i = 0, j = s.length() - 1; i <= j; i++, j--) {
            sb.append(s.charAt(i));
            if (i != j) sb.append(s.charAt(j));
        }
        System.out.println("Saida: " + sb);
    }
}
