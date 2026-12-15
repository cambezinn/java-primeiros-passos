package t01_estruturasequencial;

import java.util.Locale;
import java.util.Scanner;

public class Bee1017 {
    public static void main(String[] args) {

        Locale.setDefault(Locale.US);
        Scanner sc = new Scanner(System.in);

        int tempo = sc.nextInt();
        int velocidadeMedia = sc.nextInt();
        int consumo = 12;

        int distanciaEmKm = tempo * velocidadeMedia;
        double litrosnecessarios = (double) distanciaEmKm / consumo;

        System.out.printf("%.3f%n", litrosnecessarios);

        sc.close();
    }
}