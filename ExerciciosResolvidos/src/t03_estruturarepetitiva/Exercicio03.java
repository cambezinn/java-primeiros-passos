/*
Exercício 1078 do Beecrowd (antigo URI)
*/

package t03_estruturarepetitiva;

import java.util.Scanner;

public class Exercicio03 {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        int N = sc.nextInt();

        if(N > 2 && N < 1000){
            for(int i = 0; i < 10; i++){
                System.out.println((i + 1) + " x " + N + " = " + ((i +1) * N));
            }
        }

        sc.close();
    }
}