package lessons.tdd;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

class RomanNumeralsTest {

    @Test
    void convertsOneToI() {
        assertEquals("I", RomanNumerals.toRoman(1));
    }

    @Test
    void convertsThreeToIIIRepeatsASymbol() {
        assertEquals("III", RomanNumerals.toRoman(3));
    }

    @Test
    void convertsFourToIVSubtractiveNotation() {
        assertEquals("IV", RomanNumerals.toRoman(4));
    }

    @Test
    void convertsNineToIX() {
        assertEquals("IX", RomanNumerals.toRoman(9));
    }

    @Test
    void convertsFiftyEightToLVIII() {
        assertEquals("LVIII", RomanNumerals.toRoman(58));
    }

    @Test
    void convertsNineteenNinetyFourToMCMXCIV() {
        assertEquals("MCMXCIV", RomanNumerals.toRoman(1994));
    }

    @Test
    void convertsTheMaximumSupportedValue3999() {
        assertEquals("MMMCMXCIX", RomanNumerals.toRoman(3999));
    }

    @Test
    void rejectsZero() {
        assertThrows(IllegalArgumentException.class, () -> RomanNumerals.toRoman(0));
    }

    @Test
    void rejectsNumbersAbove3999() {
        assertThrows(IllegalArgumentException.class, () -> RomanNumerals.toRoman(4000));
    }
}
