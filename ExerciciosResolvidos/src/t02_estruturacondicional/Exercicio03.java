/*
Fazer um programa para ler três números inteiros. Em seguida, mostrar qual o
menos dentre os três números lidos. Em caso de empate mostrar apenas uma vez.

EXEMPLO:
Entrada:            Saída:
7 3 8               MENOR = 3

Entrada:
5 12 5              MENOR = 5

Entrada:
9 9 9               MENOR = 9
 */

package t02_estruturacondicional;

import java.util.Scanner;

public class Exercicio03 {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        int A = sc.nextInt();
        int B = sc.nextInt();
        int C = sc.nextInt();

        int menor = A;

        if(B < A && B < C){
            menor = B;
        }else{
            if(C < A && C < B){
                menor = C;
            }
        }

        System.out.println( "MENOR = " + menor);

        sc.close();
    }
}