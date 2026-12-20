package t03_estruturarepetitiva;

import java.util.Scanner;

public class Bee1131 {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        int golsInter = sc.nextInt();
        int golsGremio = sc.nextInt();
        int vitoriasInter = 0, vitoriasGremio = 0, empates = 0;

        int grenais = 1;

        if(golsInter > golsGremio) {
            vitoriasInter++;
        }else {
            if(golsGremio > golsInter) {
                vitoriasGremio++;
            }else {
                empates++;
            }
        }

        int opcao = 1;

        while(opcao != 2) {
            System.out.println("Novo grenal (1-sim 2-nao)");
            opcao = sc.nextInt();

            if(opcao == 1) {
                grenais++;

                golsInter = sc.nextInt();
                golsGremio = sc.nextInt();

                if(golsInter > golsGremio) {
                    vitoriasInter++;
                }else {
                    if(golsGremio > golsInter) {
                        vitoriasGremio++;
                    }else {
                        empates++;
                    }
                }
            }else {
                break;
            }
        }


        System.out.println(grenais + " grenais");
        System.out.println("Inter:" + vitoriasInter);
        System.out.println("Gremio:" + vitoriasGremio);
        System.out.println("Empates:" + empates);

        if(vitoriasInter > vitoriasGremio) {
            System.out.println("Inter venceu mais");
        }else {
            if(vitoriasGremio > vitoriasInter) {
                System.out.println("Gremio venceu mais");
            }
        }

        sc.close();
    }
}