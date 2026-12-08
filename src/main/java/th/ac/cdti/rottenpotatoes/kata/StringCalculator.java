package th.ac.cdti.rottenpotatoes.kata;

import java.util.ArrayList;
import java.util.List;

/** String calculator kata: sums the numbers in a string separated by commas or newlines. */
public final class StringCalculator {

    private StringCalculator() {}

    /**
     * Returns the sum of numbers separated by commas or newlines, or 0 for the empty string.
     *
     * @throws IllegalArgumentException if any number is negative
     */
    public static int add(String numbers) {
        if (numbers.isEmpty()) {
            return 0;
        }
        String[] parts = numbers.split("[,\n]");
        List<String> negatives = new ArrayList<>();
        int sum = 0;

        for (String part : parts) {
            int num = Integer.parseInt(part);
            if (num < 0) {
                negatives.add(String.valueOf(num));
            }
            sum += num;
        }

        if (!negatives.isEmpty()) {
            throw new IllegalArgumentException(
                    "negatives not allowed: " + String.join(", ", negatives));
        }

        return sum;
    }
}
