public class Main {

    static class BankAccount {
        private String accountHolder;
        private double balance;

        public BankAccount(String accountHolder, double balance) {
            this.accountHolder = accountHolder;
            setBalance(balance);
        }

        public String getAccountHolder() {
            return accountHolder;
        }

        public double getBalance() {
            return balance;
        }

        public void setBalance(double balance) {
    if (balance >= 0) {
        this.balance = balance;
    } else {
        System.out.println("Error: Balance cannot be negative!");
    }
}

        public void deposit(double amount) {
            if (amount > 0) {
                balance += amount;
            }
        }

        public void withdraw(double amount) {
            if (amount > 0 && amount <= balance) {
                balance -= amount;
            }
        }
    }

    public static void main(String[] args) {

        // Test Case 1: Create account
        BankAccount account =
                new BankAccount("Radhika", 5000);

        System.out.println("Account Holder: "
                + account.getAccountHolder());

        System.out.println("Initial Balance: "
                + account.getBalance());

        // Test Case 2: Deposit
        account.deposit(2000);

        // Test Case 3: Withdraw
        account.withdraw(1000);

        // Test Case 4: Negative balance
        account.setBalance(-500);

        // Test Case 5: Withdraw more than balance
        account.withdraw(10000);

        // Test Case 6: Create account with negative balance
        BankAccount account2 =
                new BankAccount("Vaishnavi", -2000);

        System.out.println("\nFinal Balance: "
                + account.getBalance());

        System.out.println("Second Account Balance: "
                + account2.getBalance());
    }
}