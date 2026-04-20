import java.util.Scanner;

class Login {
    void login(String email) {
        System.out.println("Login with email: " + email);
    }

    void login(long phone) {
        System.out.println("Login with phone: " + phone);
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Login obj = new Login();

        System.out.println("Enter 1 for Email Login");
        System.out.println("Enter 2 for Phone Login");
        int choice = sc.nextInt();

        if (choice == 1) {
            System.out.print("Enter Email: ");
            String email = sc.next();
            obj.login(email);
        } 
        else if (choice == 2) {
            System.out.print("Enter Phone: ");
            long phone = sc.nextLong();
            obj.login(phone);
        } 
        else {
            System.out.println("Invalid choice");
        }

        sc.close();
    }
}