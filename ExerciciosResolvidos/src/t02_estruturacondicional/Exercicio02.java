/*
Exercício 1036 do Beecrowd (antigo URI)
 */

package t02_estruturacondicional;

import java.util.Locale;
import java.util.Scanner;

public class Exercicio02 {
    public static void main(String[] args) {

        Locale.setDefault(Locale.US);
        Scanner sc = new Scanner(System.in);

        double A = sc.nextDouble();
        double B = sc.nextDouble();
        double C = sc.nextDouble();

        double delta = Math.pow(B, 2) - (4 * A * C);

        if(A == 0.0) {
            System.out.println("Impossivel calcular");
        }else {
            if(delta < 0) {
                System.out.println("Impossivel calcular");
            }else {
                if(delta == 0) {
                    double R1 = ((-1 * B) + Math.sqrt(delta)) / (2 * A);
                    double R2 = ((-1 * B) - Math.sqrt(delta)) / (2 * A);

                    System.out.printf("R1 = %.5f%n", R1);
                    System.out.printf("R2 = %.5f%n", R2);
                }else {
                    double R1 = ((-1 * B) + Math.sqrt(delta)) / (2 * A);
                    double R2 = ((-1 * B) - Math.sqrt(delta)) / (2 * A);

                    System.out.printf("R1 = %.5f%n", R1);
                    System.out.printf("R2 = %.5f%n", R2);
                }
            }
        }

        sc.close();
    }
}