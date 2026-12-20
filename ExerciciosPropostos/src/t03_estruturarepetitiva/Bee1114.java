package t03_estruturarepetitiva;

import java.util.Scanner;

public class Bee1114 {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        int senha = sc.nextInt();

        if(senha == 2002) {
            System.out.println("Acesso Permitido");
        }else {
            do {
                System.out.println("Senha Invalida");
                senha = sc.nextInt();
            }while(senha != 2002);

            System.out.println("Acesso Permitido");
        }

        sc.close();
    }
}