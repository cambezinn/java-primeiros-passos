package t02_estruturacondicional;

import java.util.Scanner;
import java.util.Locale;


public class Bee1051 {
    public static void main(String[] args) {

        Locale.setDefault(Locale.US);
        Scanner sc = new Scanner(System.in);

        double salario = sc.nextDouble();

        if(salario <= 2000.00) {
            System.out.println("Isento");
        }else {
            if(salario > 2000.00 && salario <= 3000.00) {
                salario = salario - 2000;
                double imposto = (salario * 0.08);
                System.out.printf("R$ %.2f\n", imposto);
            }else {
                if(salario > 3000.00 && salario <= 4500.00) {
                    salario = salario - 2000 - 1000;
                    double imposto = (salario * 0.18) + (1000 * 0.08);
                    System.out.printf("R$ %.2f\n", imposto);
                }else {
                    salario = salario - 2000 - 1000 - 1500;
                    double imposto = (salario * 0.28) + (1500 * 0.18) + (1000 * 0.08);
                    System.out.printf("R$ %.2f\n", imposto);
                }
            }
        }

        sc.close();
    }
}