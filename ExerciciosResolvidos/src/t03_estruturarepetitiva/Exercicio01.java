/*
Exercício 1113 do Beecrowd (antigo URI)
 */

package t03_estruturarepetitiva;

import java.util.Scanner;

public class Exercicio01 {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        int a = sc.nextInt();
        int b = sc.nextInt();

        if (a != b){
            while (a != b){
                if (a > b) {
                    System.out.println("Decrescente");
                }else{
                    if (a < b) {
                        System.out.println("Crescente");
                    }
                }
                a = sc.nextInt();
                b = sc.nextInt();
            }
        }else{
            return;
        }

        sc.close();
    }
}