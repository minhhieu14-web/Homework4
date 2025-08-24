package Lec5_Loops;

import java.util.Scanner;

public class Ex1CalculatetheSumofNumbersfrom1toN {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n;
        int sum = 0;
        do {
            System.out.print("N = ");
            n = sc.nextInt();
        } while (n < 0);
        for (int i = 1; i <= n; i++) {
            sum += i;
        }
        System.out.println("The sum of numbers from 1 to " + n + " is: " + sum);
    }
}
