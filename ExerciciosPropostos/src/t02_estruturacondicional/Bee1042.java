package t02_estruturacondicional;

import java.util.Scanner;

public class Bee1042 {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        int valor1 = sc.nextInt();
        int valor2 = sc.nextInt();
        int valor3 = sc.nextInt();

        int menorValor = valor1;
        if(valor2 < menorValor) {
            menorValor = valor2;
        }
        if(valor3 < menorValor) {
            menorValor = valor3;
        }

        int maiorValor = valor1;
        if(valor2 > maiorValor) {
            maiorValor = valor2;
        }
        if(valor3 > maiorValor) {
            maiorValor = valor3;
        }

        int valorMeio = valor1 + valor2 + valor3 - menorValor - maiorValor;

        System.out.println(menorValor);
        System.out.println(valorMeio);
        System.out.println(maiorValor);

        System.out.println();
        System.out.println(valor1);
        System.out.println(valor2);
        System.out.println(valor3);

        sc.close();
    }
}