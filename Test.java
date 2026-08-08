import java.util.Scanner;
import java.util.Random;

public class Test {
    public static void main(String[] args) {
        Scanner scan = new Scanner(System.in);
        Random rand = new Random();
        int attempt, guess, number, min, max;

        System.out.println("Please input how many attempts you would like to have in this Guessing Game.");
        attempt = scan.nextInt();
        System.out.println("Please input the lowest the random number can be in this Guessing Game.");
        min = scan.nextInt();
        System.out.println("Please input the highest the random number can be in this Guessing Game.");
        max = scan.nextInt();

        number = rand.nextInt(max, min);

        for (int i = 0; i < attempt; i++) {
            System.out.println("Give your guess as to what the random number is.");
            guess = scan.nextInt();
            if (guess > max) {
                System.out.println("You went over the max amount!");
                i = i - 1;
            } else if (guess < min) {
                
            }
        }
    }
}
