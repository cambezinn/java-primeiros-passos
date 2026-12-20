package t03_estruturarepetitiva;

import java.util.Scanner;

public class Bee1145 {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        int x = sc.nextInt();
        int y = sc.nextInt();

        for(int i = 1; i <= y; i++) {
            if(i % x == 0){
                System.out.print(i);
                System.out.println();
            }else {
                System.out.print(i + " ");
            }
        }

        sc.close();
    }
}