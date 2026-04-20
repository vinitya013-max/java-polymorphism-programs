import java.util.Scanner;

class PlaceOrder {

    void placeOrder() {
        System.out.println("Normal order placed");
    }

    void placeOrder(String item) {
        System.out.println("Order placed for: " + item);
    }

    void placeOrder(String item, int qty) {
        System.out.println("Order placed for: " + item + ", Qty: " + qty);
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        PlaceOrder obj = new PlaceOrder();

        System.out.println("1. Normal Order");
        System.out.println("2. Order with Item");
        System.out.println("3. Order with Item and Quantity");
        System.out.print("Enter your choice: ");
        int choice = sc.nextInt();

        if (choice == 1) {
            obj.placeOrder();
        } 
        else if (choice == 2) {
            System.out.print("Enter item name: ");
            String item = sc.next();
            obj.placeOrder(item);
        } 
        else if (choice == 3) {
            System.out.print("Enter item name: ");
            String item = sc.next();
            System.out.print("Enter quantity: ");
            int qty = sc.nextInt();
            obj.placeOrder(item, qty);
        } 
        else {
            System.out.println("Invalid choice");
        }

        sc.close();
    }
}