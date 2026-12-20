package t03_estruturarepetitiva;

import java.util.Scanner;

public class Bee1158 {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        int n = sc.nextInt();

        for(int i = 1; i <= n; i++) {

            int x = sc.nextInt();
            int y = sc.nextInt();
            int soma = 0, contador = 0;

            for(int j = x; contador < y; j++) {
                if(j % 2 != 0) {
                    soma += j;
                    contador++;
                }
            }

            System.out.println(soma);
        }

        sc.close();
    }
}