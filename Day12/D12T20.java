package Day12;

class Payment {

    void processPayment() {
        System.out.println("Processing Payment...");
    }
}

class UPIPayment extends Payment {

    String upiId;

    UPIPayment(String upiId) {
        this.upiId = upiId;
    }

    @Override
    void processPayment() {
        System.out.println("UPI Payment Successful");
        System.out.println("UPI ID: " + upiId);
    }
}

class CardPayment extends Payment {

    String cardNumber;

    CardPayment(String cardNumber) {
        this.cardNumber = cardNumber;
    }

    @Override
    void processPayment() {
        System.out.println("Card Payment Successful");
        System.out.println("Card Number: " + cardNumber);
    }
}

class NetBankingPayment extends Payment {

    String bankName;

    NetBankingPayment(String bankName) {
        this.bankName = bankName;
    }

    @Override
    void processPayment() {
        System.out.println("Net Banking Payment Successful");
        System.out.println("Bank Name: " + bankName);
    }
}

public class D12T20 {

    public static void main(String[] args) {

        Payment p1 = new UPIPayment("kishu@ybl");
        Payment p2 = new CardPayment("4567XXXX1234");
        Payment p3 = new NetBankingPayment("SBI");

        p1.processPayment();
        System.out.println();

        p2.processPayment();
        System.out.println();

        p3.processPayment();
    }
}