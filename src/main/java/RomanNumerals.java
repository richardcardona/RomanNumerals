import java.io.PrintStream;

/**
 *     Class converts arabic numeral to a roman numeral string
 */
public final class RomanNumerals {

    /**
     * Main method to test and print all roman numeral strings.
     * @param args  unused
     */
    public static void main(String[] args) {
        RomanNumerals romanNumerals = new RomanNumerals();
        System.out.printf(romanNumerals.arabicToRoman(-1));
        System.out.printf(romanNumerals.arabicToRoman(0));
        System.out.printf(romanNumerals.arabicToRoman(4000));

        int maxLen       = 0;
        String maxString = "";
        for (int i = 1; i < 4000; ++i) {
            final String converted = romanNumerals.arabicToRoman(i);
            System.out.println(converted);
            
            if (converted.length() > maxLen) {
                maxLen = converted.trim().length();
                maxString = converted;
            }
        }
        System.out.printf("Longest roman numeral string is %s (%d)%n", maxString, maxLen);
    }

    /**
         * Helper class to hold arabic numeral to roman numeral string values.
         */
        record ArabicToRoman(int numericValue, String stringValue) {
        /**
         * Pairs a specific arabic numeral to its roman number equivalent.
         *
         * @param numericValue Arabic numeral value
         * @param stringValue  roman numeral equivalent string
         */
        ArabicToRoman {
        }

            /**
             * arabic numeral value getter
             *
             * @return Arabic numeral value
             */
            @Override
            public int numericValue() {
                return numericValue;
            }

            /**
             * roman numeral string getter
             *
             * @return roman numeral string
             */
            @Override
            public String stringValue() {
                return stringValue;
            }
        }

    /**
     *  Converts an arabic numeral to a roman numeral string,
     * @param num value from 0-3999 to convert to a roman numeral string
     * @return roman numeral representation of num
     */
    public String arabicToRoman(int num) {
        final StringBuilder builder = new StringBuilder();
        if (num <= 0 || num > 3999) {
            return "";
        }
        final ArabicToRoman[] conversions = {
                new ArabicToRoman(1000, "M"),
                new ArabicToRoman(900, "CM"),
                new ArabicToRoman(500, "D"),
                new ArabicToRoman(400, "CD"),
                new ArabicToRoman(100, "C"),
                new ArabicToRoman(90, "XC"),
                new ArabicToRoman(50, "L"),
                new ArabicToRoman(40, "XL"),
                new ArabicToRoman(10, "X"),
                new ArabicToRoman(9, "IX"),
                new ArabicToRoman(5, "V"),
                new ArabicToRoman(4, "IV"),
                new ArabicToRoman(1, "I")
        };
        for (final ArabicToRoman convert : conversions) {
            while (num >= convert.numericValue()) {
                builder.append(convert.stringValue());
                num -= convert.numericValue();
            }
        }
        // return String.format("%15s", builder.toString());
        return builder.toString();
    }
}
