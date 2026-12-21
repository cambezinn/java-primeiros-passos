package t04_vetores;

import java.util.Locale;
import java.util.Scanner;

public class Vetores04 {
    public static void main(String[] args) {

        Locale.setDefault(Locale.US);
        Scanner sc = new Scanner(System.in);

        int N = sc.nextInt();

        double[] vetor = new double[N];

        for (int i=0; i<N; i++) {
            vetor[i] = sc.nextDouble();
        }

        double soma = 0.0;

        for (int i=0; i<N; i++) {
            soma = soma + vetor[i];
        }

        double media = soma / N;
        System.out.printf("%.3f%n", media);

        for (int i=0; i<N; i++) {
            if (vetor[i] < media) {
                System.out.printf("%.1f%n", vetor[i]);
            }
        }

        sc.close();
    }
}