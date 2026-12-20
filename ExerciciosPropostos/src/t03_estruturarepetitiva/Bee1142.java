package t03_estruturarepetitiva;

import java.util.Scanner;

public class Bee1142 {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        int n = sc.nextInt();
        int mult = n * 4;

        for(int i = 1; i < mult; i += 4) {
            System.out.println(i + " " + (i + 1) + " " + (i + 2) + " PUM");
        }

        sc.close();
    }
}