package Lec5_Loops;
import java.util.Scanner;
public class Ex5CalculateFactorial {
        public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("N = ");
        int n = sc.nextInt();
        int x = 1;
        for (int i = 1;i <= n;i++){
            x *= i;
        }
        System.out.println("The factorial of "+n+" is: "+x);
    }
}
