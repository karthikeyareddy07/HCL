public class EncapsulatedAccountDemo {
    public static void main(String[] args) {
        Account account = new Account("A-104", 250.00);
        account.deposit(75.50);
        account.withdraw(40.00);

        System.out.println("Account: " + account.getAccountNumber());
        System.out.printf("Balance: %.2f%n", account.getBalance());
    }

    private static final class Account {
        private final String accountNumber;
        private double balance;

        private Account(String accountNumber, double openingBalance) {
            if (accountNumber == null || accountNumber.trim().isEmpty()) {
                throw new IllegalArgumentException("Account number is required.");
            }
            if (openingBalance < 0) {
                throw new IllegalArgumentException("Opening balance cannot be negative.");
            }
            this.accountNumber = accountNumber;
            this.balance = openingBalance;
        }

        private String getAccountNumber() {
            return accountNumber;
        }

        private double getBalance() {
            return balance;
        }

        private void deposit(double amount) {
            requirePositiveAmount(amount);
            balance += amount;
        }

        private void withdraw(double amount) {
            requirePositiveAmount(amount);
            if (amount > balance) {
                throw new IllegalStateException("Insufficient funds.");
            }
            balance -= amount;
        }

        private static void requirePositiveAmount(double amount) {
            if (!Double.isFinite(amount) || amount <= 0) {
                throw new IllegalArgumentException("Amount must be positive and finite.");
            }
        }
    }
}
