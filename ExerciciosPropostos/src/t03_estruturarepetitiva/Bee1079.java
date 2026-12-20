package t03_estruturarepetitiva;

import java.util.Scanner;
import java.util.Locale;

public class Bee1079 {
    public static void main(String[] args) {

        Locale.setDefault(Locale.US);
        Scanner sc = new Scanner(System.in);

        int n = sc.nextInt();

        for(int i = 0; i < n; i++) {
            double n1 = sc.nextDouble();
            double n2 = sc.nextDouble();
            double n3 = sc.nextDouble();

            double media = ((2 * n1) + (3 * n2) + (5 * n3)) / (2 + 3 + 5);
            System.out.printf("%.1f\n", media);
        }

        sc.close();
    }
}