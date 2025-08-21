package Lec5_Loops;

import java.util.Scanner;

public class Ex10DrawanIsoscelesTrianglewithAsterisks {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter h: ");
        int h = sc.nextInt();
        for (int i = 1; i <= h; i++) {
            for (int z = 1; z <= h - i; z++) {
                System.out.print(" ");
            }
            for (int j = 1; j <= 2 * i - 1; j++) {
                if (j == 1 || j == 2 * i - 1 || i == h) {
                    System.out.print("*");
                } else {
                    System.out.print(" ");
                }
            }
            System.out.println();

        }
    }
}
