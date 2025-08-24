package Lec5_Loops;
import java.util.Scanner;
public class Ex3DrawaRectanglewithAsterisks {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter the height and width of a rectangle: ");
        int h = sc.nextInt(), w = sc.nextInt();
        for(int i=0; i<h; i++){
            for(int j=0; j<w; j++){
                System.out.print("*");
            }
            System.out.println();
        }
    }
}
