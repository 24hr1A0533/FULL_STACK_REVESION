package Day12;

interface PaymentGateway {

    void makePayment();

    void refundPayment();
}

class UPI implements PaymentGateway {

    @Override
    public void makePayment() {
        System.out.println("UPI Payment Successful");
    }

    @Override
    public void refundPayment() {
        System.out.println("UPI Refund Successful");
    }
}

class CreditCard implements PaymentGateway {

    @Override
    public void makePayment() {
        System.out.println("Credit Card Payment Successful");
    }

    @Override
    public void refundPayment() {
        System.out.println("Credit Card Refund Successful");
    }
}

class DebitCard implements PaymentGateway {

    @Override
    public void makePayment() {
        System.out.println("Debit Card Payment Successful");
    }

    @Override
    public void refundPayment() {
        System.out.println("Debit Card Refund Successful");
    }
}

public class D12T23 {

    public static void main(String[] args) {

        PaymentGateway p1 = new UPI();
        PaymentGateway p2 = new CreditCard();
        PaymentGateway p3 = new DebitCard();

        p1.makePayment();
        p1.refundPayment();

        System.out.println();

        p2.makePayment();
        p2.refundPayment();

        System.out.println();

        p3.makePayment();
        p3.refundPayment();
    }
}