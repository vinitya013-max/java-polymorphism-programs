import java.util.Scanner;

class EmployeeBonus {
    double calculateBonus() {
        return 1000;
    }
}

class ManagerBonus extends EmployeeBonus {
    double calculateBonus() {
        return 5000;
    }
}

class WorkerBonus extends EmployeeBonus {
    double calculateBonus() {
        return 2000;
    }
}

public class Salary {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        EmployeeBonus e;

        System.out.println("Select Employee Type:");
        System.out.println("1. Manager");
        System.out.println("2. Worker");
        System.out.println("3. General Employee");

        int choice = sc.nextInt();

        if (choice == 1) {
            e = new ManagerBonus();
        } 
        else if (choice == 2) {
            e = new WorkerBonus();
        } 
        else {
            e = new EmployeeBonus();
        }

        double bonus = e.calculateBonus();
        System.out.println("Bonus Amount: ₹" + bonus);

        sc.close();
    }
}