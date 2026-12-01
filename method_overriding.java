
class Payment {

    void pay(double amount) {
        System.out.println("Making a payment of " + amount);
    }
}

// Child class 1
class CreditCardPayment extends Payment {

    @Override
    void pay(double amount) {
        System.out.println("Paid Rs." + amount + " using Credit Card");
    }
}

// Child class 2
class UPIPayment extends Payment {

    @Override
    void pay(double amount) {
        System.out.println("Paid Rs." + amount + " using UPI");
    }
}

// Child class 3
class CashPayment extends Payment {

    @Override
    void pay(double amount) {
        System.out.println("Paid Rs." + amount + " using Cash");
    }
}

// Main class
public class Main {

    public static void main(String[] args) {

        Payment p;

        p = new CreditCardPayment();
        p.pay(5000);

        p = new UPIPayment();
        p.pay(2000);

        p = new CashPayment();
        p.pay(1000);
    }
}
