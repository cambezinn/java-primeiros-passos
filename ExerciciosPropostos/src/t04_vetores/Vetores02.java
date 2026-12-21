package t04_vetores;

import java.util.Scanner;

public class Vetores02 {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        int N = sc.nextInt();

        int[] vetor = new int[N];

        for (int i=0; i<N; i++) {
            vetor[i] = sc.nextInt();
        }

        for (int i=0; i<N; i++) {
            if (vetor[i] % 2 == 0) {
                System.out.print(vetor[i] + " ");
            }
        }

        System.out.println();

        int quantidadeDePares = 0;
        for (int i=0; i<N; i++) {
            if (vetor[i] % 2 == 0) {
                quantidadeDePares++;
            }
        }

        System.out.println(quantidadeDePares);

        sc.close();
    }
}