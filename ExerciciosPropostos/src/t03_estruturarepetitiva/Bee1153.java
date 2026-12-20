package t03_estruturarepetitiva;

import java.util.Scanner;

public class Bee1153 {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        int n = sc.nextInt();
        int fat = n;

        for(int i = 1; i < n; i++) {
            fat = fat * (n-i);
        }

        System.out.println(fat);

        sc.close();
    }
}