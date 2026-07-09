package lessons.tdd;

import java.util.LinkedHashMap;
import java.util.Map;

public final class RomanNumerals {

    private static final Map<Integer, String> VALUES = new LinkedHashMap<>();

    static {
        VALUES.put(1000, "M");
        VALUES.put(900, "CM");
        VALUES.put(500, "D");
        VALUES.put(400, "CD");
        VALUES.put(100, "C");
        VALUES.put(90, "XC");
        VALUES.put(50, "L");
        VALUES.put(40, "XL");
        VALUES.put(10, "X");
        VALUES.put(9, "IX");
        VALUES.put(5, "V");
        VALUES.put(4, "IV");
        VALUES.put(1, "I");
    }

    private RomanNumerals() {
    }

    public static String toRoman(int number) {
        if (number < 1 || number > 3999) {
            throw new IllegalArgumentException("number must be between 1 and 3999");
        }

        int remaining = number;
        StringBuilder result = new StringBuilder();

        for (Map.Entry<Integer, String> entry : VALUES.entrySet()) {
            int value = entry.getKey();
            String symbol = entry.getValue();
            while (remaining >= value) {
                result.append(symbol);
                remaining -= value;
            }
        }

        return result.toString();
    }
}
