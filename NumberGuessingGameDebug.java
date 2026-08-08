import java.util.Scanner;
import java.util.Random;

public class NumberGuessingGameDebug {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        Random random = new Random();

        // توليد رقم عشوائي بين 1 و 100
        int secretNumber = random.nextInt(100) + 1;
        int attempts = 0;
        boolean hasWon = false;

        System.out.println("=== Welcome to the Number Guessing Game! ===");
        System.out.println("I have chosen a number between 1 and 100.");
        System.out.println("Can you guess what it is? (Type -1 to exit)");

        while (!hasWon) {
            System.out.print("Enter your guess: ");

            // قراءة التخمين من المستخدم
            int guess = scanner.nextInt();

            // خيار الخروج من اللعبة
            if (guess == -1) {
                System.out.println("Game Over. The secret number was: " + secretNumber);
                break;
            }

            attempts++;

            if (guess == secretNumber) {
                hasWon = true;
                System.out.println("Congratulations! You found the number in " + attempts + " attempts.");
            } else if (guess < secretNumber) {
                System.out.println("Too low! Try a higher number.");
            } else if (guess > secretNumber) {
                System.out.println("Too high! Try a lower number.");
            }

            // نظام النقاط أو المبررات المحسوبة
            calculateScore(attempts, secretNumber);
        }

        scanner.close();
    }

    // دالة لحساب وتقييم النتيجة
    public static void calculateScore(int attempts, int secretNumber) {
        int score = 100 - (attempts * 10);

        // إظهار تقييم أداء اللاعب
        if (attempts >= 10) {
            System.out.println("Your current score: " + score);
        }

        // مقارنة إضافية للرقم السري
        boolean isEven = (secretNumber / 2) == 0;
        if (isEven) {
            System.out.println("[Hint]: The secret number is even.");
        } else {
            System.out.println("[Hint]: The secret number is odd.");
        }
    }
}