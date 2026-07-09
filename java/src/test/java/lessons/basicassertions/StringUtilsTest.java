package lessons.basicassertions;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Nested;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

// Arrange-Act-Assert (AAA): set up inputs, call the method, check the result.
class StringUtilsTest {

    @Nested
    @DisplayName("reverse")
    class Reverse {
        @Test
        @DisplayName("reverses a simple word")
        void reversesASimpleWord() {
            // Arrange
            String input = "hello";

            // Act
            String result = StringUtils.reverse(input);

            // Assert
            assertEquals("olleh", result);
        }

        @Test
        @DisplayName("returns an empty string when given an empty string")
        void returnsEmptyStringForEmptyInput() {
            assertEquals("", StringUtils.reverse(""));
        }
    }

    @Nested
    @DisplayName("isPalindrome")
    class IsPalindrome {
        @Test
        void recognizesASimplePalindrome() {
            assertTrue(StringUtils.isPalindrome("racecar"));
        }

        @Test
        void ignoresCaseAndPunctuation() {
            assertTrue(StringUtils.isPalindrome("A man, a plan, a canal: Panama"));
        }

        @Test
        void rejectsANonPalindrome() {
            assertFalse(StringUtils.isPalindrome("hello"));
        }
    }

    @Nested
    @DisplayName("capitalize")
    class Capitalize {
        @Test
        void capitalizesTheFirstLetter() {
            assertEquals("World", StringUtils.capitalize("world"));
        }

        @Test
        void handlesEmptyStringWithoutThrowing() {
            assertEquals("", StringUtils.capitalize(""));
        }
    }

    @Nested
    @DisplayName("wordCount")
    class WordCount {
        @Test
        void countsWordsSeparatedBySingleSpaces() {
            assertEquals(4, StringUtils.wordCount("the quick brown fox"));
        }

        @Test
        void collapsesExtraWhitespaceBetweenWords() {
            assertEquals(3, StringUtils.wordCount("  too    many   spaces "));
        }

        @Test
        void returnsZeroForWhitespaceOnlyString() {
            assertEquals(0, StringUtils.wordCount("   "));
        }
    }
}
