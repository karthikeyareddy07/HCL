class BankAcoount {
    private String name;
    private double balance;

    BankAcoount(String name, double balance) {
        this.name = name;
        if (balance > 0) {
            this.balance = balance;
        }
    }

    public void deposit(double amount) {
        if (amount > 0) {
            balance += amount;
            System.out.println("added amount");
        } else {
            System.out.println("Invalid amount");
        }
    }

    public void withdraw(double amount) {
        if (amount < 0) {
            System.out.println("Invalid amount");
        } else if (amount > balance) {
            System.out.println("Insufficient balance");
        } else {
            balance -= amount;
            System.out.println("withdraw amount done");
        }
    }

    public double getBalance() {
        return balance;
    }

    public String getname() {
        return name;
    }
}

class encap {
    public static void main(String[] args) {
        BankAcoount account = new BankAcoount("sri", 5000);
        System.out.println(
                "Account Holder: " + account.getname());

        System.out.println(
                "Initial Balance: " + account.getBalance());

        account.deposit(1000);

        account.withdraw(1500);

        account.withdraw(60000);

        account.deposit(-500);

        System.out.println(
                "Final Balance: " + account.getBalance());

    }
}