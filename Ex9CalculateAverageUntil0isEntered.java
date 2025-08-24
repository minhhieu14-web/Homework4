package Lec5_Loops;
import java.util.Scanner;
public class Ex9CalculateAverageUntil0isEntered {
    public static void main(String[] args) {
       Scanner sc = new Scanner(System.in);
        double sum = 0, cnt = -1;
        double n;
        do {
            System.out.print("Enter a number (enter 0 to stop): ");
            n = sc.nextInt();
            sum += n;
            cnt++;
        } while(n != 0);
        System.out.println("The average is: "+ (sum/cnt)); 
    }
}
