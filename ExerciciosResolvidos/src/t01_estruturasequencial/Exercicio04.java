/*
Exercício 1019 do Beecrowd (antigo URI)
*/

package t01_estruturasequencial;

import java.util.Scanner;

public class Exercicio04 {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        int N = sc.nextInt();

        int horas = N / 3600;
        int resto = N % 3600;
        int minutos = resto / 60;
        int segundos = resto % 60;

        System.out.println(horas + ":" + minutos + ":" + segundos);

        sc.close();
    }
}