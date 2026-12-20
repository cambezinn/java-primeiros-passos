package t02_estruturacondicional;

import java.util.Scanner;
import java.util.Locale;

public class Bee1065 {
    public static void main(String[] args) {

        Locale.setDefault(Locale.US);
        Scanner sc = new Scanner(System.in);

        int valor1 = sc.nextInt();
        int valor2 = sc.nextInt();
        int valor3 = sc.nextInt();
        int valor4 = sc.nextInt();
        int valor5 = sc.nextInt();

        int contador = 0;

        if(valor1 % 2 == 0) {
            contador++;
        }
        if(valor2 % 2 == 0) {
            contador++;
        }
        if(valor3 % 2 == 0) {
            contador++;
        }
        if(valor4 % 2 == 0) {
            contador++;
        }
        if(valor5 % 2 == 0) {
            contador++;
        }

        System.out.println(contador + " valores pares");

        sc.close();
    }
}