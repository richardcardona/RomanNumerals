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
                maxLen = converted.length();
                maxString = converted;
            }
        }
        System.out.printf("Longest roman numeral string is %s (%d)%n", maxString, maxLen);
    }

    /**
     * Helper class to hold arabic numeral to roman numeral string values.
     */
    static class ArabicToRoman {
        private final int numericValue;
        private final String stringValue;

        /**
         * Pairs a specific arabic numeral to its roman number equivalent.
         * @param numericValue arabic numeral value
         * @param stringValue  roman numeral equivalent string
         */
        public ArabicToRoman(int numericValue, String stringValue) {
             this.numericValue = numericValue;
             this.stringValue = stringValue;
        }

        /**
         * arabic numeral value getter
         * @return arabic numeral value
         */
        public int getNumericValue() {
            return numericValue;
        }

        /**
         *  roman numeral string getter
         * @return roman numeral string
         */
        public String getStringValue() {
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
            while (num >= convert.getNumericValue()) {
                builder.append(convert.getStringValue());
                num -= convert.getNumericValue();
            }
        }
        return builder.toString();
    }
}
