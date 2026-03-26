import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        // First login
        if (!Login.loginUser()) {
            System.out.println("Access Denied!");
            return;   // stop program if login fails
        }

        Scanner sc = new Scanner(System.in);
        int choice;

        do {
            System.out.println("\n===== ONLINE SHOPPING CART =====");
            System.out.println("1. View Products");
            System.out.println("2. Add to Cart");
            System.out.println("3. View Cart");
            System.out.println("4. Remove Item");
            System.out.println("5. Generate Bill");
            System.out.println("6. Exit");
            System.out.print("Enter choice: ");

            choice = sc.nextInt();

            switch (choice) {
                case 1: ShoppingCartSystem.displayProducts(); break;
                case 2: ShoppingCartSystem.addToCart(); break;
                case 3: ShoppingCartSystem.viewCart(); break;
                case 4: ShoppingCartSystem.removeItem(); break;
                case 5: ShoppingCartSystem.generateBill(); break;
                case 6: System.out.println("Thank you!"); break;
                default: System.out.println("Invalid choice!");
            }

        } while (choice != 6);

        sc.close();
    }
}