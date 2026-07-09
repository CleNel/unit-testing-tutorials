import pytest

from roman_numerals import to_roman


class TestToRoman:
    def test_converts_1_to_I(self):
        assert to_roman(1) == "I"

    def test_converts_3_to_III_repeats_a_symbol(self):
        assert to_roman(3) == "III"

    def test_converts_4_to_IV_subtractive_notation(self):
        assert to_roman(4) == "IV"

    def test_converts_9_to_IX(self):
        assert to_roman(9) == "IX"

    def test_converts_58_to_LVIII(self):
        assert to_roman(58) == "LVIII"

    def test_converts_1994_to_MCMXCIV(self):
        assert to_roman(1994) == "MCMXCIV"

    def test_converts_the_maximum_supported_value_3999(self):
        assert to_roman(3999) == "MMMCMXCIX"

    def test_rejects_zero(self):
        with pytest.raises(ValueError):
            to_roman(0)

    def test_rejects_numbers_above_3999(self):
        with pytest.raises(ValueError):
            to_roman(4000)

    def test_rejects_non_integers(self):
        with pytest.raises(ValueError):
            to_roman(1.5)
