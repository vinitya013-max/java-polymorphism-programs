import java.util.Scanner;

class TransportPoly {
    double calculateFare() {
        return 0;
    }
}

class BusFare extends TransportPoly {
    double calculateFare() {
        return 50;
    }
}

class TaxiFare extends TransportPoly {
    double calculateFare() {
        return 150;
    }
}

public class Transport {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        TransportPoly t;

        System.out.println("1. Bus");
        System.out.println("2. Taxi");

        int choice = sc.nextInt();

        if (choice == 1) {
            t = new BusFare();
        } else if (choice == 2) {
            t = new TaxiFare();
        } else {
            t = new TransportPoly();
        }

        System.out.println("Fare: ₹" + t.calculateFare());

        sc.close();
    }
}