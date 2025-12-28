/**
 * IntegerToRoman.java
 * <p>
 * Simple utility to convert integers to Roman numerals (supports 1..3999).
 * <p>
 * Example:
 *   IntegerToRoman.toRoman(1994) -> "MCMXCIV"
 */
public final class IntegerToRoman {

    private IntegerToRoman() { /* no instances */ }

    private static final int[] VALUES = {
        1000, 900, 500, 400,
        100, 90, 50, 40,
        10, 9, 5, 4,
        1
    };

    private static final String[] SYMBOLS = {
        "M", "CM", "D", "CD",
        "C", "XC", "L", "XL",
        "X", "IX", "V", "IV",
        "I"
    };

    /**
     * Convert an integer to a Roman numeral string.
     *
     * @param number integer to convert; must be between 1 and 3999 (inclusive)
     * @return Roman numeral representation
     * @throws IllegalArgumentException if number is outside 1..3999
     */
    public static String toRoman(int number) {
        if (number <= 0 || number > 3999) {
            throw new IllegalArgumentException("Number must be in range 1..3999 (got " + number + ")");
        }

        StringBuilder sb = new StringBuilder();
        int remaining = number;

        for (int i = 0; i < VALUES.length; i++) {
            while (remaining >= VALUES[i]) {
                sb.append(SYMBOLS[i]);
                remaining -= VALUES[i];
            }
            if (remaining == 0) {
                break;
            }
        }

        return sb.toString();
    }

    /**
     * Quick CLI for manual testing.
     * Usage: java IntegerToRoman 1994
     */
    public static void main(String[] args) {
        if (args.length == 0) {
            // Print a few examples
            int[] examples = {1, 4, 9, 58, 2025, 3999};
            for (int ex : examples) {
                System.out.printf("%d -> %s%n", ex, toRoman(ex));
            }
            return;
        }

        try {
            int value = Integer.parseInt(args[0]);
            System.out.println(toRoman(value));
        } catch (NumberFormatException e) {
            System.err.println("Invalid integer: " + args[0]);
        } catch (IllegalArgumentException e) {
            System.err.println(e.getMessage());
        }
    }
}