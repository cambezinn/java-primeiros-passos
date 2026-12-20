package t03_estruturarepetitiva;

import java.util.Scanner;

public class Bee1101 {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        int M = sc.nextInt();
        int N = sc.nextInt();

        int menor = M;
        int maior = N;

        if(M <= 0 || N <= 0){
            return;
        }else{
            while(M > 0 && N > 0){
                menor = M;
                maior = N;

                int soma = 0;

                if(N < M){
                    menor = N;
                    maior = M;
                }

                for(int i = menor; i <= maior; i++){
                    soma = soma + i;

                    System.out.print(i + " ");
                }

                System.out.println("Sum=" + soma);

                M = sc.nextInt();
                N = sc.nextInt();
            }
        }

        sc.close();
    }
}