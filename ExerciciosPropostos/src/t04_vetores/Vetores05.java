package t04_vetores;

import java.util.Locale;
import java.util.Scanner;

public class Vetores05 {
    public static void main(String[] args) {

        Locale.setDefault(Locale.US);
        Scanner sc = new Scanner(System.in);

        int N = sc.nextInt();

        double[] vetor = new double[N];

        for (int i=0; i<N; i++) {
            vetor[i] = sc.nextDouble();
        }

        double somaDosPares = 0.0;
        int quantidadeDePares = 0;

        for (int i=0; i<N; i++) {
            if (vetor[i] % 2 == 0) {
                somaDosPares = somaDosPares + vetor[i];
                quantidadeDePares++;
            }
        }

        if (quantidadeDePares == 0) {
            System.out.println("Nao havia nenhum numero par");
        }
        else {
            double media = somaDosPares / quantidadeDePares;
            System.out.printf("%.1f%n", media);
        }

        sc.close();
    }
}