package t01_estruturasequencial;

import java.util.Scanner;

public class Bee1061 {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        String leitorPalavra = sc.next();
        int diaInicio = sc.nextInt();
        int horaInicio = sc.nextInt();
        leitorPalavra = sc.next();
        int minutoInicio = sc.nextInt();
        leitorPalavra = sc.next();
        int segundoInicio = sc.nextInt();

        leitorPalavra = sc.next();
        int diaFinal = sc.nextInt();
        int horaFinal = sc.nextInt();
        leitorPalavra = sc.next();
        int minutoFinal = sc.nextInt();
        leitorPalavra = sc.next();
        int segundoFinal = sc.nextInt();

        int diaInicioEmSegundos = (diaInicio * 24 * 3600) + (horaInicio * 3600) + (minutoInicio * 60) + segundoInicio;
        int diaFinalEmSegundos = (diaFinal * 24 * 3600) + (horaFinal * 3600) + (minutoFinal * 60) + segundoFinal;
        int diferencaEmSegundos = diaFinalEmSegundos -  diaInicioEmSegundos;

        int diasTotais = diferencaEmSegundos / (24 * 3600);
        int horasTotais = diferencaEmSegundos % (24 * 3600) / 3600;
        int minutosTotais = diferencaEmSegundos % (24 * 3600) % 3600 / 60;
        int segundosTotais = diferencaEmSegundos % (24 * 3600) % 3600 % 60;

        System.out.println(diasTotais + " dia(s)");
        System.out.println(horasTotais + " hora(s)");
        System.out.println(minutosTotais + " minuto(s)");
        System.out.println(segundosTotais + " segundo(s)");

        sc.close();
    }
}