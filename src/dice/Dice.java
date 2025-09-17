package dice;

import java.util.Random;

public final class Dice {
    private Dice() {}

    // Core implementation
    public static RollResult rollNDice(int n, Random rng) {
        int[] vals = new int[n];
        for (int i = 0; i < n; i++) {
            vals[i] = rng.nextInt(6) + 1; // 1..6
        }
        return new RollResult(vals);
    }

    // Alias (some code may call this name)
    public static RollResult rollDice(int n, Random rng) {
        return rollNDice(n, rng);
    }
}

