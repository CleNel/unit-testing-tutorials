from string_utils import reverse, is_palindrome, capitalize, word_count


# Arrange-Act-Assert (AAA): set up inputs, call the function, check the result.
class TestReverse:
    def test_reverses_a_simple_word(self):
        # Arrange
        text = "hello"

        # Act
        result = reverse(text)

        # Assert
        assert result == "olleh"

    def test_returns_empty_string_for_empty_input(self):
        assert reverse("") == ""


class TestIsPalindrome:
    def test_recognizes_a_simple_palindrome(self):
        assert is_palindrome("racecar") is True

    def test_ignores_case_and_punctuation(self):
        assert is_palindrome("A man, a plan, a canal: Panama") is True

    def test_rejects_a_non_palindrome(self):
        assert is_palindrome("hello") is False


class TestCapitalize:
    def test_capitalizes_the_first_letter(self):
        assert capitalize("world") == "World"

    def test_handles_empty_string_without_raising(self):
        assert capitalize("") == ""


class TestWordCount:
    def test_counts_words_separated_by_single_spaces(self):
        assert word_count("the quick brown fox") == 4

    def test_collapses_extra_whitespace_between_words(self):
        assert word_count("  too    many   spaces ") == 3

    def test_returns_zero_for_whitespace_only_string(self):
        assert word_count("   ") == 0
