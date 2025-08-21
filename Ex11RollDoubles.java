package Lec5_Loops;

import java.util.Random;

public class Ex11RollDoubles {

    public static void main(String[] args) {
        Random rand = new Random();

        int count = 0;
        int die1 = rand.nextInt(6) + 1;
        int die2 = rand.nextInt(6) + 1;

        while (die1 != die2) {
            count++;
            System.out.println("Roll " + count + ": " + die1 + " and " + die2);
            die1 = rand.nextInt(6) + 1;
            die2 = rand.nextInt(6) + 1;
        }
        count++;
        System.out.println("Roll " + count + ": " + die1 + " and " + die2);
        System.out.println("You rolled doubles after " + count + " tries!");
    }
}
