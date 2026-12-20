package t03_estruturarepetitiva;

import java.util.Scanner;

public class Bee1154 {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        int n = sc.nextInt();
        int soma = n;
        int contador = 1;

        while(n >= 0) {
            n = sc.nextInt();
            soma += n;
            contador++;
        }

        soma = soma - n;
        contador --;

        double media = (double) soma / contador;

        System.out.printf("%.2f\n",media);

        sc.close();
    }
}