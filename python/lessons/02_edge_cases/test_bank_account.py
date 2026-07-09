import pytest

from bank_account import BankAccount, InsufficientFundsError


class TestConstruction:
    def test_starts_at_zero_by_default(self):
        account = BankAccount()
        assert account.balance == 0

    def test_accepts_a_positive_initial_balance(self):
        account = BankAccount(100)
        assert account.balance == 100

    def test_rejects_a_negative_initial_balance(self):
        with pytest.raises(ValueError):
            BankAccount(-50)


class TestDeposit:
    # pytest.mark.parametrize runs the same test body across a table of
    # inputs, instead of copy-pasting near-identical tests.
    @pytest.mark.parametrize(
        "amount,expected_balance",
        [
            (10, 10),
            (0.5, 0.5),
            (1000, 1000),
        ],
    )
    def test_adds_amount_to_balance(self, amount, expected_balance):
        account = BankAccount()
        account.deposit(amount)
        assert account.balance == expected_balance

    def test_rejects_a_deposit_of_zero(self):
        account = BankAccount()
        with pytest.raises(ValueError):
            account.deposit(0)

    def test_rejects_a_negative_deposit(self):
        account = BankAccount()
        with pytest.raises(ValueError):
            account.deposit(-10)


class TestWithdraw:
    def test_subtracts_a_valid_amount_from_balance(self):
        account = BankAccount(100)
        account.withdraw(40)
        assert account.balance == 60

    def test_allows_withdrawing_the_entire_balance_down_to_zero(self):
        account = BankAccount(50)
        account.withdraw(50)
        assert account.balance == 0

    def test_raises_insufficient_funds_when_overdrawing(self):
        account = BankAccount(30)
        with pytest.raises(InsufficientFundsError):
            account.withdraw(31)

    def test_rejects_a_withdrawal_of_zero(self):
        account = BankAccount(30)
        with pytest.raises(ValueError):
            account.withdraw(0)
