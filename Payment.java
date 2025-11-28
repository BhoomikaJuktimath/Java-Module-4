class Payment {
    void pay() {
        System.out.println("Processing generic payment...");
    }
}

class CreditCardPayment extends Payment {
    void pay() {
        System.out.println("Payment using Credit Card");
    }
}

class UPIPayment extends Payment {
    void pay() {
        System.out.println("Payment using UPI");
    }
}

class NetBankingPayment extends Payment {
    void pay() {
        System.out.println("Payment using Net Banking");
    }
}

public class PaymentTest {
    public static void main(String[] args) {

        Payment p;   // reference of parent class

        p = new CreditCardPayment(); 
        p.pay();    // CreditCard version runs

        p = new UPIPayment();
        p.pay();    // UPI version runs

        p = new NetBankingPayment();
        p.pay();    // NetBanking version runs
    }
}
