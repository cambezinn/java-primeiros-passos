package t02_estruturacondicional;

import java.util.Scanner;

public class Bee1046 {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        int hora1 = sc.nextInt();
        int hora2 = sc.nextInt();

        if(hora1 == hora2) {
            System.out.println("O JOGO DUROU 24 HORA(S)");
        }else {
            if(hora2 > hora1) {
                System.out.println("O JOGO DUROU " + (hora2 - hora1) + " HORA(S)");
            }else {
                System.out.println("O JOGO DUROU " + (24 - (hora1 - hora2)) + " HORA(S)");
            }
        }

        sc.close();
    }
}