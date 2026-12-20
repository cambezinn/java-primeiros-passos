package t02_estruturacondicional;

import java.util.Scanner;

public class Bee1070 {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        int x = sc.nextInt();
        int contador = 0;

        while(contador < 6) {
            if(x % 2 == 1) {
                System.out.println(x);
                x += 2;
            }else {
                System.out.println(x + 1);
                x +=2;
            }
            contador++;
        }

        sc.close();
    }
}