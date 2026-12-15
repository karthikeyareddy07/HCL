import java.math.BigDecimal;

public class EncapsulatedAccountDemo {
    public static void main(String[] args) {
        Account account = new Account("A-104", new BigDecimal("250.00"));
        account.deposit(new BigDecimal("75.50"));
        account.withdraw(new BigDecimal("40.00"));

        System.out.println("Account: " + account.getAccountNumber());
        System.out.println("Balance: " + account.getBalance());
    }

    private static final class Account {
        private final String accountNumber;
        private BigDecimal balance;

        private Account(String accountNumber, BigDecimal openingBalance) {
            if (accountNumber == null || accountNumber.trim().isEmpty()) {
                throw new IllegalArgumentException("Account number is required.");
            }
            if (openingBalance == null) {
                throw new IllegalArgumentException("Opening balance is required.");
            }
            if (openingBalance.signum() < 0) {
                throw new IllegalArgumentException("Opening balance cannot be negative.");
            }
            this.accountNumber = accountNumber;
            this.balance = openingBalance;
        }

        private String getAccountNumber() {
            return accountNumber;
        }

        private BigDecimal getBalance() {
            return balance;
        }

        private void deposit(BigDecimal amount) {
            requirePositiveAmount(amount);
            balance = balance.add(amount);
        }

        private void withdraw(BigDecimal amount) {
            requirePositiveAmount(amount);
            if (amount.compareTo(balance) > 0) {
                throw new IllegalStateException("Insufficient funds.");
            }
            balance = balance.subtract(amount);
        }

        private static void requirePositiveAmount(BigDecimal amount) {
            if (amount == null || amount.signum() <= 0) {
                throw new IllegalArgumentException("Amount must be positive.");
            }
        }
    }
}
