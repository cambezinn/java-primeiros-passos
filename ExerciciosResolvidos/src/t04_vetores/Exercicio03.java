/*
Fazer um programa para ler um número N, depois nome (apenas uma
palavra sem espaços), idade e altura de N pessoas, conforme exemplo.
Depois, mostrar na tela a altura média das pessoas, e mostrar também a
porcentagem de pessoas com menos de 16 anos.

EXEMPLO:
Entrada:                Saída:
5                       Altura média: 1.69
Joao 15 1.82;           Pessoas com menos de 16 anos: 40.0%
Maria 16 1.60
Teresa 14 1.58
Carlos 21 1.65
Paulo 17 1.78
*/

package t04_vetores;

import java.util.Locale;
import java.util.Scanner;

public class Exercicio03 {
    public static void main(String[] args) {

        Locale.setDefault(Locale.US);
        Scanner sc = new Scanner(System.in);

        int N = sc.nextInt();

        String  vetorNome [] = new String[N];
        int vetorIdade [] = new int[N];
        double vetorAltura [] = new double[N];

        double somaAltura = 0;
        int quantMenorDe16 = 0;

        for(int i = 0; i < N; i++){
            vetorNome[i] = sc.next();
            vetorIdade[i] = sc.nextInt();
            vetorAltura[i] = sc.nextDouble();
        }

        for(int i = 0; i < N; i++){
            somaAltura += vetorAltura[i];
        }

        for(int i = 0; i < N; i++){
            if(vetorIdade[i] < 16){
                quantMenorDe16++;
            }
        }

        double mediaAltura = somaAltura / N;
        double pMenorDe16 = (double) (quantMenorDe16 * 100) / N;

        System.out.printf("Altura média: %.2f%n", mediaAltura);
        System.out.printf("Pessoas com menos de 16 anos: %.1f%%%n ", pMenorDe16);

        sc.close();
    }
}