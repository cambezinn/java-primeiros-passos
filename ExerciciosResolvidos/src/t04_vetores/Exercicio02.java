/*
Faça um programa que leia N números reais e armazene-os em um vetor.
Em seguida:
- Imprimir todos os elementos do vetor
- Mostrar na tela a soma e a média dos elementos do vetor.

EXEMPLO:
Entrada:                     Saída:
4                            8.0 4.0 10.0 14.0
8.0 4.0 10.0 14.0            36.00
                             9.00
*/

package t04_vetores;

import java.util.Locale;
import java.util.Scanner;

public class Exercicio02 {
    public static void main(String[] args) {

        Locale.setDefault(Locale.US);
        Scanner sc = new Scanner(System.in);

        int N = sc.nextInt();
        double vetorDouble[] = new double[N];

        double soma = 0;

        for(int i = 0; i < N; i++){
            vetorDouble[i] = sc.nextDouble();
        }

        for(int i = 0; i < N; i++){
            System.out.printf("%.1f ", vetorDouble[i]);
        }

        for(int i = 0; i < N; i++){
            soma += vetorDouble[i];
        }

        double media = soma / N;

        System.out.println();
        System.out.printf("%.2f%n", soma);
        System.out.printf("%.2f%n", media);

        sc.close();
    }
}