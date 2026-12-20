/*
Exercício 1071 do Beecrowd (antigo URI)
*/

package t03_estruturarepetitiva;

import java.util.Scanner;

public class Exercicio04 {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        int X = sc.nextInt();
        int Y = sc.nextInt();

        int aux;
        int soma = 0;

        if (Y < X){
            aux = X;
            X = Y;
            Y = aux;
        }

        for (int i = X+1; i < Y; i++){
            if( i % 2 != 0){
                soma = soma + i;
            }
        }

        System.out.println(soma);

        sc.close();
    }
}