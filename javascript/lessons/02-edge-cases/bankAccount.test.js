const { BankAccount, InsufficientFundsError } = require("./bankAccount");

describe("BankAccount construction", () => {
  it("starts at a balance of 0 by default", () => {
    const account = new BankAccount();
    expect(account.balance).toBe(0);
  });

  it("accepts a positive initial balance", () => {
    const account = new BankAccount(100);
    expect(account.balance).toBe(100);
  });

  it("rejects a negative initial balance", () => {
    expect(() => new BankAccount(-50)).toThrow(RangeError);
  });
});

describe("deposit", () => {
  // it.each lets us run the same assertion across a table of inputs,
  // instead of copy-pasting near-identical tests.
  it.each([
    [10, 10],
    [0.5, 0.5],
    [1000, 1000],
  ])("adds %d to the balance, resulting in %d", (amount, expected) => {
    const account = new BankAccount();
    account.deposit(amount);
    expect(account.balance).toBe(expected);
  });

  it("rejects a deposit of zero", () => {
    const account = new BankAccount();
    expect(() => account.deposit(0)).toThrow(RangeError);
  });

  it("rejects a negative deposit", () => {
    const account = new BankAccount();
    expect(() => account.deposit(-10)).toThrow(RangeError);
  });
});

describe("withdraw", () => {
  it("subtracts a valid amount from the balance", () => {
    const account = new BankAccount(100);
    account.withdraw(40);
    expect(account.balance).toBe(60);
  });

  it("allows withdrawing the entire balance down to zero", () => {
    const account = new BankAccount(50);
    account.withdraw(50);
    expect(account.balance).toBe(0);
  });

  it("throws InsufficientFundsError when withdrawing more than the balance", () => {
    const account = new BankAccount(30);
    expect(() => account.withdraw(31)).toThrow(InsufficientFundsError);
  });

  it("rejects a withdrawal of zero", () => {
    const account = new BankAccount(30);
    expect(() => account.withdraw(0)).toThrow(RangeError);
  });
});
