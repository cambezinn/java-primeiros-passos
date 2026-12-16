/*
Fazer um programa para ler o nome (apenas uma palavra) e idade de duas pessoas.
Ao final mostrar uma mensagem com os nomes e a idade média entre essas pessoas,
com uma casa decimal, conforme exemplo.

EXEMPLO:
Entrada:                    Saída:
Maria 19                    A idade média de Maria e Joaquim é de 19.5 anos
Joaquim 20
 */

package t01_estruturasequencial;

import java.util.Locale;
import java.util.Scanner;

public class Exercicio03 {
    public static void main(String[] args) {

        Locale.setDefault(Locale.US);
        Scanner sc = new Scanner(System.in);

        String nome1 = sc.next();
        int idade1 = sc.nextInt();
        String nome2 = sc.next();
        int idade2 = sc.nextInt();

        double media = (double) (idade1 + idade2) / 2;

        System.out.println("A idade média de " + nome1 + " e " + nome2 + " é de " + String.format("%.1f", media) + " anos");

        sc.close();
    }
}