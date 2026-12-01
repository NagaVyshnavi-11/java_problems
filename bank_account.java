class BankAccount {
    int accountNumber;
    String accountHolder;
    double balance;

    
    void deposit(double amount) {
        if (amount > 0) {
            balance = balance + amount;
            System.out.println("Deposited: " + amount);
        } else {
            System.out.println("Invalid deposit amount");
        }
    }


    void withdraw(double amount) {
        if (amount <= 0) {
            System.out.println("Invalid withdrawal amount");
        } else if (amount > balance) {
            System.out.println("Insufficient balance");
        } else {
            balance = balance - amount;
            System.out.println("Withdrawn: " + amount);
        }
    }


    void checkBalance() {
        System.out.println("Account Holder: " + accountHolder);
        System.out.println("Account Number: " + accountNumber);
        System.out.println("Available Balance: " + balance);
    }

    public static void main(String[] args) {

        
        BankAccount a1 = new BankAccount();
        a1.accountNumber = 101;
        a1.accountHolder = "vyshnavi";
        a1.balance = 5000;

        
        BankAccount a2 = new BankAccount();
        a2.accountNumber = 102;
        a2.accountHolder = "vyshu";
        a2.balance = 3000;

    
        System.out.println("First Account");
        a1.deposit(2000);
        a1.withdraw(1000);
        a1.checkBalance();

        System.out.println("");

    
        System.out.println("Second Account");
        a2.deposit(1500);
        a2.withdraw(500);
        a2.checkBalance();
    }
}







