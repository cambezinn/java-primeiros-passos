package t02_estruturacondicional;

import java.util.Scanner;

public class Bee1047 {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        int hora1 = sc.nextInt();
        int min1 = sc.nextInt();

        int hora2 = sc.nextInt();
        int min2 = sc.nextInt();

        int minTotal1 = (hora1 * 60) + min1;
        int minTotal2 = (hora2 * 60) + min2;

        if (hora1 == hora2 && min1 == min2) {
            System.out.println("O JOGO DUROU 24 HORA(S) E 0 MINUTO(S)");
        }else {
            if (minTotal2 > minTotal1) {

                int total = minTotal2 - minTotal1;
                int horaTotal = total / 60;
                int minTotal = total % 60;
                System.out.println("O JOGO DUROU " + horaTotal + " HORA(S) E " + minTotal + " MINUTO(S)" );
            }else {
                int total = (24 * 60) - (minTotal1 - minTotal2);
                int horaTotal = total /60;
                int minTotal = total % 60;
                System.out.println("O JOGO DUROU " + horaTotal + " HORA(S) E " + minTotal + " MINUTO(S)" );

            }
        }

        sc.close();
    }
}