_VALUES = [
    (1000, "M"),
    (900, "CM"),
    (500, "D"),
    (400, "CD"),
    (100, "C"),
    (90, "XC"),
    (50, "L"),
    (40, "XL"),
    (10, "X"),
    (9, "IX"),
    (5, "V"),
    (4, "IV"),
    (1, "I"),
]


def to_roman(number):
    if not isinstance(number, int) or isinstance(number, bool) or number < 1 or number > 3999:
        raise ValueError("number must be an integer between 1 and 3999")

    remaining = number
    result = []

    for value, symbol in _VALUES:
        while remaining >= value:
            result.append(symbol)
            remaining -= value

    return "".join(result)
