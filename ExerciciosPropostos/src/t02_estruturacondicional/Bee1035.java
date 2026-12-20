package t02_estruturacondicional;

import java.util.Scanner;

public class Bee1035 {
    public static void main(String[] args) {

        Scanner sc = new Scanner (System.in);

        int A = sc.nextInt();
        int B = sc.nextInt();
        int C = sc.nextInt();
        int D = sc.nextInt();

        int somaAB = A + B;
        int somaCD = C + D;

        if((B > C) && (D > A) && (somaCD > somaAB) && (C > 0) && (D > 0) && (A % 2 == 0)) {
            System.out.println("Valores aceitos");
        }else {
            System.out.println("Valores nao aceitos");
        }

        sc.close();
    }
}