package t02_estruturacondicional;

import java.util.Scanner;

public class Bee1066 {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        int valor1 = sc.nextInt();
        int valor2 = sc.nextInt();
        int valor3 = sc.nextInt();
        int valor4 = sc.nextInt();
        int valor5 = sc.nextInt();

        int contador = 0, contadorNeg = 0;
        int pares = 0, impares = 0;

        if(valor1 > 0) {
            contador++;
        }else {
            if(valor1 < 0) {
                contadorNeg++;
            }
        }
        if(Math.abs(valor1) % 2 == 0) {
            pares++;
        }else {
            impares++;
        }

        if(valor2 > 0) {
            contador++;
        }else {
            if(valor2 < 0) {
                contadorNeg++;
            }
        }
        if(Math.abs(valor2) % 2 == 0) {
            pares++;
        }else {
            impares++;
        }

        if(valor3 > 0) {
            contador++;
        }else {
            if(valor3 < 0) {
                contadorNeg++;
            }
        }
        if(Math.abs(valor3) % 2 == 0) {
            pares++;
        }else {
            impares++;
        }

        if(valor4 > 0) {
            contador++;
        }else {
            if(valor4 < 0) {
                contadorNeg++;
            }
        }
        if(Math.abs(valor4) % 2 == 0) {
            pares++;
        }else {
            impares++;
        }

        if(valor5 > 0) {
            contador++;
        }else {
            if(valor5 < 0) {
                contadorNeg++;
            }
        }
        if(Math.abs(valor5) % 2 == 0) {
            pares++;
        }else {
            impares++;
        }

        System.out.println(pares + " valor(es) par(es)");
        System.out.println(impares + " valor(es) impar(es)");
        System.out.println(contador + " valor(es) positivo(s)");
        System.out.println(contadorNeg + " valor(es) negativo(s)");

        sc.close();
    }
}