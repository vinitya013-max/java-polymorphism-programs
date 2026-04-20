import java.util.Scanner;

public class MetalBill {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        double copperPrice, ironPrice;
        double copperKg, ironKg;
        double total = 0;

        int choice = 1;

        while (choice == 1) {

            System.out.println("Enter Copper price per kg:");
            copperPrice = sc.nextDouble();

            System.out.println("Enter Copper quantity (kg):");
            copperKg = sc.nextDouble();

            System.out.println("Enter Iron price per kg:");
            ironPrice = sc.nextDouble();

            System.out.println("Enter Iron quantity (kg):");
            ironKg = sc.nextDouble();

            double copperTotal = copperPrice * copperKg;
            double ironTotal = ironPrice * ironKg;

            total = copperTotal + ironTotal;

            System.out.println("Copper Cost: Rs" + copperTotal);
            System.out.println("Iron Cost: Rs" + ironTotal);
            System.out.println("Total Cost: Rs" + total);

            System.out.println("Do you want to calculate again? (1 = Yes / 0 = No)");
            choice = sc.nextInt();
        }

        sc.close();
    }
}