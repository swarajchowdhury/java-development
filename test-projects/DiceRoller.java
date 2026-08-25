import java.util.Scanner;
import java.util.Random;

public class DiceRoller {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Random rand = new Random();

        System.out.print("Enter number of dice to roll: ");
        int n = sc.nextInt();

        System.out.println("\nRolling " + n + " dice...");
        for (int i = 1; i <= n; i++) {
            int roll = rand.nextInt(6) + 1; // generates 1–6
            System.out.println("Die " + i + ": " + roll);
        }

        sc.close();
    }
} 

