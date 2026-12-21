

abstract class Payment {
    final int transactionId;
    double amount;

    Payment(int id, double amount) {
        transactionId = id;
        this.amount = amount;
    }

    void validate() {
        System.out.println("Transaction Validated");
    }

    abstract void process();
}

class CreditCard extends Payment {
    CreditCard(int id, double amount) {
        super(id, amount);
    }

    void process() {
        System.out.println("Credit Card Payment: " + amount);
    }
}

class UPI extends Payment {
    UPI(int id, double amount) {
        super(id, amount);
    }

    void process() {
        System.out.println("UPI Payment: " + amount);
    }
}

class NetBanking extends Payment {
    NetBanking(int id, double amount) {
        super(id, amount);
    }

    void process() {
        System.out.println("Net Banking Payment: " + amount);
    }
}

public class PaymentGateway {
    public static void main(String[] args) {
        Payment p1 = new CreditCard(101, 2000);
        Payment p2 = new UPI(102, 1500);
        Payment p3 = new NetBanking(103, 3000);

        p1.validate();
        p1.process();

        p2.validate();
        p2.process();

        p3.validate();
        p3.process();
    }
}
