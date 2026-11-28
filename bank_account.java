class BankAccount {
    int accountNumber;
    String accountHolder;
    double balance;

    void deposit(double amount) {
        if (amount > 0) {
            balance += amount;
            System.out.println("Money Deposited");
        } else {
            System.out.println("Invalid Amount");
        }
    }

    void withdraw(double amount) {
        if (amount > 0 && amount <= balance) {
            balance -= amount;
            System.out.println("Money Withdraw");
        } else {
            System.out.println("Invalid Withdraw");
        }
    }

    void checkBalance() {
        System.out.println("Account Holder: " + accountHolder);
        System.out.println("Account Number: " + accountNumber);
        System.out.println("Balance: " + balance);
    }

    public static void main(String[] args) {

        // First Account
        BankAccount a1 = new BankAccount();

        a1.accountNumber = 101;
        a1.accountHolder = "vyshnavi";
        a1.balance = 5000;

        a1.deposit(1000);
        a1.withdraw(2000);
        a1.checkBalance();


        // Second Account
        BankAccount a2 = new BankAccount();

        a2.accountNumber = 102;
        a2.accountHolder = "Hindu";
        a2.balance = 10000;

        a2.deposit(2000);
        a2.withdraw(3000);
        a2.checkBalance();
    }
}