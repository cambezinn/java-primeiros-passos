package t01_estruturasequencial;

import java.util.Locale;
import java.util.Scanner;

public class Bee1021 {
    public static void main(String[] args) {

        Locale.setDefault(Locale.US);
        Scanner sc = new Scanner(System.in);

        double valor = sc.nextDouble();

        int nota100 = (int) valor / 100;
        int nota50 = (int) valor % 100 / 50;
        int nota20 = (int) valor % 100 % 50 / 20;
        int nota10 = (int) valor % 100 % 50 % 20 / 10;
        int nota5 = (int) valor % 100 % 50 % 20 % 10 / 5;
        int nota2 = (int) valor % 100 % 50 % 20 % 10 % 5 / 2;
        int moeda1 = (int) valor % 100 % 50 % 20 % 10 % 5 % 2;

        int valorCentavos = (int) Math.round((valor - (int) valor) * 100);

        int moeda050 = valorCentavos / 50;
        valorCentavos = valorCentavos % 50;
        int moeda025 = valorCentavos / 25;
        valorCentavos = valorCentavos % 25;
        int moeda010 = valorCentavos / 10;
        valorCentavos = valorCentavos % 10;
        int moeda005 = valorCentavos / 5;
        valorCentavos = valorCentavos % 5;
        int moeda001 = valorCentavos;

        System.out.println("NOTAS:");
        System.out.println(nota100 + " nota(s) de R$ 100.00");
        System.out.println(nota50 + " nota(s) de R$ 50.00");
        System.out.println(nota20 + " nota(s) de R$ 20.00");
        System.out.println(nota10 + " nota(s) de R$ 10.00");
        System.out.println(nota5 + " nota(s) de R$ 5.00");
        System.out.println(nota2 + " nota(s) de R$ 2.00");

        System.out.println("MOEDAS:");
        System.out.println(moeda1 + " moeda(s) de R$ 1.00");
        System.out.println(moeda050 + " moeda(s) de R$ 0.50");
        System.out.println(moeda025 + " moeda(s) de R$ 0.25");
        System.out.println(moeda010 + " moeda(s) de R$ 0.10");
        System.out.println(moeda005 + " moeda(s) de R$ 0.05");
        System.out.println(moeda001 + " moeda(s) de R$ 0.01");

        sc.close();
    }
}