class InsufficientFundsError extends Error {
  constructor(message) {
    super(message);
    this.name = "InsufficientFundsError";
  }
}

class BankAccount {
  constructor(initialBalance = 0) {
    if (initialBalance < 0) {
      throw new RangeError("Initial balance cannot be negative");
    }
    this.balance = initialBalance;
  }

  deposit(amount) {
    if (amount <= 0) {
      throw new RangeError("Deposit amount must be positive");
    }
    this.balance += amount;
    return this.balance;
  }

  withdraw(amount) {
    if (amount <= 0) {
      throw new RangeError("Withdrawal amount must be positive");
    }
    if (amount > this.balance) {
      throw new InsufficientFundsError(
        `Cannot withdraw ${amount}; balance is only ${this.balance}`
      );
    }
    this.balance -= amount;
    return this.balance;
  }
}

module.exports = { BankAccount, InsufficientFundsError };
