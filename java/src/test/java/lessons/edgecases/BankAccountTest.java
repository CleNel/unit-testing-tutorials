package lessons.edgecases;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Nested;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

class BankAccountTest {

    @Nested
    @DisplayName("construction")
    class Construction {
        @Test
        void startsAtZeroByDefault() {
            BankAccount account = new BankAccount();
            assertEquals(0, account.getBalance());
        }

        @Test
        void acceptsAPositiveInitialBalance() {
            BankAccount account = new BankAccount(100);
            assertEquals(100, account.getBalance());
        }

        @Test
        void rejectsANegativeInitialBalance() {
            assertThrows(IllegalArgumentException.class, () -> new BankAccount(-50));
        }
    }

    @Nested
    @DisplayName("deposit")
    class Deposit {
        // @ParameterizedTest runs the same test body across a table of inputs,
        // instead of copy-pasting near-identical tests.
        @ParameterizedTest(name = "depositing {0} results in a balance of {1}")
        @CsvSource({
                "10, 10",
                "0.5, 0.5",
                "1000, 1000",
        })
        void addsAmountToBalance(double amount, double expectedBalance) {
            BankAccount account = new BankAccount();
            account.deposit(amount);
            assertEquals(expectedBalance, account.getBalance());
        }

        @Test
        void rejectsADepositOfZero() {
            BankAccount account = new BankAccount();
            assertThrows(IllegalArgumentException.class, () -> account.deposit(0));
        }

        @Test
        void rejectsANegativeDeposit() {
            BankAccount account = new BankAccount();
            assertThrows(IllegalArgumentException.class, () -> account.deposit(-10));
        }
    }

    @Nested
    @DisplayName("withdraw")
    class Withdraw {
        @Test
        void subtractsAValidAmountFromBalance() {
            BankAccount account = new BankAccount(100);
            account.withdraw(40);
            assertEquals(60, account.getBalance());
        }

        @Test
        void allowsWithdrawingTheEntireBalanceDownToZero() {
            BankAccount account = new BankAccount(50);
            account.withdraw(50);
            assertEquals(0, account.getBalance());
        }

        @Test
        void throwsInsufficientFundsWhenOverdrawing() {
            BankAccount account = new BankAccount(30);
            assertThrows(InsufficientFundsException.class, () -> account.withdraw(31));
        }

        @Test
        void rejectsAWithdrawalOfZero() {
            BankAccount account = new BankAccount(30);
            assertThrows(IllegalArgumentException.class, () -> account.withdraw(0));
        }
    }
}
