const { toRoman } = require("./romanNumerals");

describe("toRoman", () => {
  it("converts 1 to I", () => {
    expect(toRoman(1)).toBe("I");
  });

  it("converts 3 to III (repeats a symbol)", () => {
    expect(toRoman(3)).toBe("III");
  });

  it("converts 4 to IV (subtractive notation)", () => {
    expect(toRoman(4)).toBe("IV");
  });

  it("converts 9 to IX", () => {
    expect(toRoman(9)).toBe("IX");
  });

  it("converts 58 to LVIII", () => {
    expect(toRoman(58)).toBe("LVIII");
  });

  it("converts 1994 to MCMXCIV", () => {
    expect(toRoman(1994)).toBe("MCMXCIV");
  });

  it("converts the maximum supported value 3999", () => {
    expect(toRoman(3999)).toBe("MMMCMXCIX");
  });

  it("rejects 0", () => {
    expect(() => toRoman(0)).toThrow(RangeError);
  });

  it("rejects numbers above 3999", () => {
    expect(() => toRoman(4000)).toThrow(RangeError);
  });

  it("rejects non-integers", () => {
    expect(() => toRoman(1.5)).toThrow(RangeError);
  });
});
