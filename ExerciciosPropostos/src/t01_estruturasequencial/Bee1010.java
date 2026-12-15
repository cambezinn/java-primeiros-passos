package t01_estruturasequencial;

import java.util.Locale;
import java.util.Scanner;

public class Bee1010 {
    public static void main(String[] args) {

        Locale.setDefault(Locale.US);
        Scanner sc = new Scanner(System.in);

        int codigoPeca1 = sc.nextInt();
        int quantidadePecas1 = sc.nextInt();
        double valorPeca1 = sc.nextDouble();

        int codigoPeca2 = sc.nextInt();
        int quantidadePecas2 = sc.nextInt();
        double valorPeca2 = sc.nextDouble();

        double valorTotal = (double) ((valorPeca1 * quantidadePecas1) + (valorPeca2 * quantidadePecas2));

        System.out.printf("VALOR A PAGAR: R$ %.2f%n", valorTotal);

        sc.close();
    }
}