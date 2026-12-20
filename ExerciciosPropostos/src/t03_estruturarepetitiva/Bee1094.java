package t03_estruturarepetitiva;

import java.util.Scanner;
import java.util.Locale;

public class Bee1094 {
    public static void main(String[] args) {

        Locale.setDefault(Locale.US);
        Scanner sc = new Scanner(System.in);

        int n = sc.nextInt();
        int total = 0, totalCoelhos = 0, totalRatos = 0, totalSapos = 0;

        for(int i = 1; i <= n; i++) {
            int quantiaCobaias = sc.nextInt();
            char idEspecie = sc.next().charAt(0);

            if(idEspecie == 'C') {
                totalCoelhos += quantiaCobaias;
            }else {
                if(idEspecie == 'R') {
                    totalRatos += quantiaCobaias;
                }else {
                    if(idEspecie == 'S') {
                        totalSapos += quantiaCobaias;
                    }
                }
            }

            total += quantiaCobaias;
        }

        System.out.println("Total: " + total + " cobaias");
        System.out.println("Total de coelhos: " + totalCoelhos);
        System.out.println("Total de ratos: " + totalRatos);
        System.out.println("Total de sapos: " + totalSapos);

        double percentualCoelhos = (double) (totalCoelhos * 100) / total;
        double percentualRatos = (double) (totalRatos * 100) / total;
        double percentualSapos = (double) (totalSapos * 100) / total;

        System.out.printf("Percentual de coelhos: %.2f %%\n", percentualCoelhos);
        System.out.printf("Percentual de ratos: %.2f %%\n", percentualRatos);
        System.out.printf("Percentual de sapos: %.2f %%\n", percentualSapos);

        sc.close();
    }
}