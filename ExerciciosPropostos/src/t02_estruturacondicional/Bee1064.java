package t02_estruturacondicional;

import java.util.Scanner;
import java.util.Locale;

public class Bee1064 {
    public static void main(String[] args) {

        Locale.setDefault(Locale.US);
        Scanner sc = new Scanner(System.in);

        double valor1 = sc.nextDouble();
        double valor2 = sc.nextDouble();
        double valor3 = sc.nextDouble();
        double valor4 = sc.nextDouble();
        double valor5 = sc.nextDouble();
        double valor6 = sc.nextDouble();

        int contador = 0;
        double soma = 0;

        if(valor1 > 0) {
            contador++;
            soma += valor1;
        }
        if(valor2 > 0) {
            contador++;
            soma += valor2;
        }
        if(valor3 > 0) {
            contador++;
            soma += valor3;
        }
        if(valor4 > 0) {
            contador++;
            soma += valor4;
        }
        if(valor5 > 0) {
            contador++;
            soma += valor5;
        }
        if(valor6 >0) {
            contador++;
            soma += valor6;
        }

        double media = (double) soma / contador;

        System.out.println(contador + " valores positivos");
        System.out.printf("%.1f\n", media);

        sc.close();
    }
}