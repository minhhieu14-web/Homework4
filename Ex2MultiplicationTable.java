package Lec5_Loops;

import java.util.Scanner;

public class Ex2MultiplicationTable {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n;
        do {
            System.out.print("Enter an integer from 2 to 9: ");
            n = sc.nextInt();
        } while (n > 9 || n < 2);
        for (int i = 1; i <= 10; i++) {
            System.out.println(n + "x" + i + "=" + (n * i));
        }
    }
}
