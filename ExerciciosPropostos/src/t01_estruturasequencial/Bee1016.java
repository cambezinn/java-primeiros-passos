package t01_estruturasequencial;

import java.util.Scanner;

public class Bee1016 {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        /*velocidade = distancia / tempo
          distancia = tempo * velocidade
          tempo = distancia / velocidade
         */

        int distanciaEmKm = sc.nextInt();
        int distanciaEmMetro = distanciaEmKm * 1000;
        int velocidade = 500; //1km/2min -> 500m/1min

        int tempo = distanciaEmMetro / velocidade;

        System.out.println(tempo + " minutos");

        sc.close();
    }
}