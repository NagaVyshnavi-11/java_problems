class Payment {

    void pay(double amount) {
        System.out.println("Payment is processing");
    }
}

class CreditCardPayment extends Payment {

    //Override
    void pay(double amount) {
        System.out.println("Paid " + amount + " using Credit Card");
    }
}

class UPIPayment extends Payment {

    //Override
    void pay(double amount) {
        System.out.println("Paid " + amount + " using UPI");
    }
}

class CashPayment extends Payment {

    //Override
    void pay(double amount) {
        System.out.println("Paid " + amount + " using Cash");
    }
}

public class Main {

    public static void main(String[] args) {

        CreditCardPayment c = new CreditCardPayment();
        c.pay(1000);

        UPIPayment u = new UPIPayment();
        u.pay(2000);

        CashPayment cash = new CashPayment();
        cash.pay(3000);
    }
}