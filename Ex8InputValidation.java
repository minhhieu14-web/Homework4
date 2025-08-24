package Lec5_Loops;
import  java.util.Scanner;
public class Ex8InputValidation {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter a number from 1 to 10: ");
        int n;
        do {
            n = sc.nextInt();
            if (n < 1 || n > 10){
                System.out.print("Invalid number, please try again: ");
            }
        } while(n < 1 || n > 10);
        System.out.println("You entered the number: "+ n);
    }
}
