package dice;

import java.util.Random;
import java.util.Scanner;
import java.util.Set;
import java.util.HashSet;

public class DiceGame {

    public static void main(String[] args) {
        new DiceGame().run();
    }

    private void run() {
        try (Scanner in = new Scanner(System.in)) {
            Random rng = new Random();

            printInTitle();

            // first roll
            pressEnter(in, "Press ENTER to roll 4 dice...");
            RollResult result = Dice.rollDice(4, rng);
            System.out.println("You rolled: " + result);

            int sum = result.getSum();

            // check instant win/lose
            if (Set.of(7, 11, 15, 21).contains(sum)) {
                System.out.println("🎉 You win! Sum = " + sum);
                return;
            }
            if (Set.of(10, 12, 19, 20, 22, 23, 24).contains(sum)) {
                System.out.println("❌ You lose! Sum = " + sum);
                return;
            }
            if (sum == 13) {
                System.out.println("💀 You lose instantly (sum = 13)!");
                return;
            }

            // goal
            int goal = sum;
            System.out.println("Your goal is now: " + goal);

            // keep rolling until win/lose
            while (true) {
                pressEnter(in, "Press ENTER to roll again...");
                result = Dice.rollDice(4, rng);
                System.out.println("You rolled: " + result);
                sum = result.getSum();

                if (sum == goal) {
                    System.out.println("🎉 You matched your goal (" + goal + ")! You win!");
                    break;
                }
                if (sum == 13) {
                    System.out.println("💀 You rolled 13. You lose!");
                    break;
                }
            }
        }
    }

    private static void printInTitle() {
        System.out.println("================================");
        System.out.println("       Four-Dice Goal Game      ");
        System.out.println("================================");
        System.out.println("Rules:");
        System.out.println(" - Win if first sum is 7, 11, 15, or 21");
        System.out.println(" - Lose if first sum is 10, 12, 19, 20, 22, 23, or 24");
        System.out.println(" - Lose instantly if you roll 13 at any time");
        System.out.println(" - Otherwise, first sum becomes your GOAL");
        System.out.println(" - Keep rolling until you match your GOAL (win) or roll 13 (lose)");
        System.out.println("================================\n");
    }

    private static void pressEnter(Scanner in, String prompt) {
        System.out.println(prompt);
        in.nextLine();
    }
}

