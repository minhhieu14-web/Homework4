package Lec5_Loops;
import java.util.Scanner;
import java.util.Random;
public class Ex7NumberGuessingGame {
     public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Random rd = new Random();
        int numberRandom = rd.nextInt(100)+1;
        boolean check = true;
        while(check){
            System.out.print("Your number: ");
            int n = sc.nextInt();
            if (n == numberRandom){
                System.out.println("Congratulations! You guessed correctly!");
                check = false;
            } else if (n > numberRandom){
                System.out.println("Your number is higher than the secret number.");
            } else {
                System.out.println("Your number is lower than the secret number.");
            }
        }
    }
}
