package dice;

import java.util.Arrays;

public class RollResult {
    private final int[] dice;
    private final int sum;

    public RollResult(int[] dice) {
        this.dice = dice;
        int s = 0;
        for (int d : dice) s += d;
        this.sum = s;
    }

    public int[] getDice() { return dice; }
    public int getSum() { return sum; }

    @Override
    public String toString() {
        return "Dice: " + Arrays.toString(dice) + "  |  Sum = " + sum;
    }
}
