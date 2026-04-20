class PaymentPoly {
    void makePayment() {
        System.out.println("General payment");
    }
}

class CreditCardPay extends PaymentPoly {
    void makePayment() {
        System.out.println("Payment by Credit Card");
    }
}

class UPIPay extends PaymentPoly {
    void makePayment() {
        System.out.println("Payment by UPI");
    }
}

public class Payment {
    public static void main(String[] args) {

        PaymentPoly p;

        p = new PaymentPoly();
        p.makePayment();

        p = new CreditCardPay();
        p.makePayment();

        p = new UPIPay();
        p.makePayment();
    }
}