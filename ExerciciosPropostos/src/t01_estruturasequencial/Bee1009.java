package t01_estruturasequencial;

import java.util.Locale;
import java.util.Scanner;

public class Bee1009 {
    public static void main(String[] args) {

        Locale.setDefault(Locale.US);
        Scanner sc = new Scanner(System.in);

        String nomeVendedor = sc.next();
        double salario = sc.nextDouble();
        double totalVendas = sc.nextDouble();

        double total = salario + (totalVendas * (15.0/100.0));

        System.out.printf("TOTAL = R$ %.2f%n", total);

        sc.close();
    }
}