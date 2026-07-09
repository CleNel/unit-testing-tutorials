import re


def reverse(text):
    return text[::-1]


def is_palindrome(text):
    normalized = re.sub(r"[^a-z0-9]", "", text.lower())
    return normalized == reverse(normalized)


def capitalize(text):
    if len(text) == 0:
        return text
    return text[0].upper() + text[1:]


def word_count(text):
    trimmed = text.strip()
    if len(trimmed) == 0:
        return 0
    return len(trimmed.split())
