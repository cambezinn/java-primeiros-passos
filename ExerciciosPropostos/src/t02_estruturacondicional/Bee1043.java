package t02_estruturacondicional;

import java.util.Scanner;

public class Bee1043 {
    public static void main(String[] args){

        Scanner sc = new Scanner(System.in);

        double a = sc.nextDouble();
        double b = sc.nextDouble();
        double c = sc.nextDouble();

        if (a + b > c && b + c > a && a + c > b) {
            System.out.printf("Perimetro = %.1f\n", (a + b + c));
        } else {
            System.out.printf("Area = %.1f\n", (c * (a + b) / 2));
        }
    }
}