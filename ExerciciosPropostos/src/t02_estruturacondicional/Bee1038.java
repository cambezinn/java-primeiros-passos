package t02_estruturacondicional;

import java.util.Scanner;
import  java.util.Locale;

public class Bee1038 {
    public static void main(String[] args) {

        Locale.setDefault(Locale.US);
        Scanner sc = new Scanner(System.in);

        int cod = sc.nextInt();
        int quantidade = sc.nextInt();

        switch(cod) {
            case 1:
                double total = (double) quantidade * 4.00;
                System.out.printf("Total: R$ %.2f\n", total);
                break;

            case 2:
                total = (double) quantidade * 4.50;
                System.out.printf("Total: R$ %.2f\n", total);
                break;

            case 3:
                total = (double) quantidade * 5.00;
                System.out.printf("Total: R$ %.2f\n", total);
                break;

            case 4:
                total = (double) quantidade * 2.00;
                System.out.printf("Total: R$ %.2f\n", total);
                break;

            case 5:
                total = (double) quantidade * 1.50;
                System.out.printf("Total: R$ %.2f\n", total);
                break;

            default:
                break;
        }

        sc.close();
    }
}