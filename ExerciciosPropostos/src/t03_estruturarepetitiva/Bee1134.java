package t03_estruturarepetitiva;

import java.util.Scanner;

public class Bee1134 {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        int entrada = sc.nextInt();

        int alcool = 0, gasolina = 0, diesel = 0;

        while(entrada != 4) {
            entrada = sc.nextInt();
            if(entrada == 1) {
                alcool++;
            }else {
                if (entrada == 2) {
                    gasolina++;
                }else {
                    if (entrada == 3) {
                        diesel++;
                    }
                }
            }
        }

        System.out.println("MUITO OBRIGADO");
        System.out.println("Alcool: " + alcool);
        System.out.println("Gasolina: " + gasolina);
        System.out.println("Diesel: " + diesel);

        sc.close();
    }
}