const { reverse, isPalindrome, capitalize, wordCount } = require("./stringUtils");

// Arrange-Act-Assert (AAA): set up inputs, call the function, check the result.
describe("reverse", () => {
  it("reverses a simple word", () => {
    // Arrange
    const input = "hello";

    // Act
    const result = reverse(input);

    // Assert
    expect(result).toBe("olleh");
  });

  it("returns an empty string when given an empty string", () => {
    expect(reverse("")).toBe("");
  });
});

describe("isPalindrome", () => {
  it("recognizes a simple palindrome", () => {
    expect(isPalindrome("racecar")).toBe(true);
  });

  it("ignores case and punctuation", () => {
    expect(isPalindrome("A man, a plan, a canal: Panama")).toBe(true);
  });

  it("rejects a non-palindrome", () => {
    expect(isPalindrome("hello")).toBe(false);
  });
});

describe("capitalize", () => {
  it("capitalizes the first letter", () => {
    expect(capitalize("world")).toBe("World");
  });

  it("handles an empty string without throwing", () => {
    expect(capitalize("")).toBe("");
  });
});

describe("wordCount", () => {
  it("counts words separated by single spaces", () => {
    expect(wordCount("the quick brown fox")).toBe(4);
  });

  it("collapses extra whitespace between words", () => {
    expect(wordCount("  too    many   spaces ")).toBe(3);
  });

  it("returns 0 for an empty or whitespace-only string", () => {
    expect(wordCount("   ")).toBe(0);
  });
});
