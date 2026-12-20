package t03_estruturarepetitiva;

import java.util.Scanner;

public class Bee1067 {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        int x = sc.nextInt();

        for(int i = 0; i < x; i++) {
            System.out.println(i+1);
            i++;
        }

        sc.close();
    }
}