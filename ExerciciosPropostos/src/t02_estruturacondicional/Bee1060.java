package t02_estruturacondicional;

import java.util.Scanner;
import java.util.Locale;

public class Bee1060 {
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

        if(valor1 > 0) {
            contador++;
        }
        if(valor2 > 0) {
            contador++;
        }
        if(valor3 > 0) {
            contador++;
        }
        if(valor4 > 0) {
            contador++;
        }
        if(valor5 > 0) {
            contador++;
        }
        if(valor6 >0) {
            contador++;
        }

        System.out.println(contador + " valores positivos");

        sc.close();
    }
}