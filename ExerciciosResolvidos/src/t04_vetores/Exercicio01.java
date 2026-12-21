/*
Façã um programa que leia N números inteiros e armazene-os em um vetor.
Em seguida, mostrar na tela todos os números negativos lidos.

EXEMPLO:
Entrada:                     Saída:
6                            -2
8 -2 9 10 -3 7               -3
                             -7
*/

package t04_vetores;

import java.util.Scanner;

public class Exercicio01 {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        int N = sc.nextInt();
        int vetorInt [] = new int[N];

        for(int i = 0; i < N; i++){
            vetorInt[i] = sc.nextInt();
        }

        for(int i = 0; i < N; i++){
            if(vetorInt[i] < 0){
                System.out.println(vetorInt[i]);
            }
        }

        sc.close();
    }
}