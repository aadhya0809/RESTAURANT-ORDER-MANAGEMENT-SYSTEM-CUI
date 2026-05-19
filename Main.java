import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        RestaurantManagement rm = new RestaurantManagement();
        int choice = 0;
        int nextId = 1;

        while (choice != 5) {
            System.out.println("\nRestaurant Menu");
            System.out.println("\n");
            System.out.println("1. Add Order");
            System.out.println("2. View Orders");
            System.out.println("3. Update Order");
            System.out.println("4. Delete Order");
            System.out.println("5. Exit");
            System.out.print("Enter your choice: ");
            choice = sc.nextInt();

            if (choice == 1) {
                System.out.println("\n Food Menu");
                System.out.println("\n");
                System.out.println("Burger - 450.0");
                System.out.println("Pizza - 500.0");
                System.out.println("Pasta - 400.0");
                System.out.println("Dimsum - 300.0");
                System.out.println("Coke - 40.0");
                System.out.println("Coffee - 200.0");

                System.out.print("Enter Customer Name: ");
                sc.nextLine();
                String name = sc.nextLine();

                System.out.print("Enter Item Name: ");
                String item = sc.nextLine();

                System.out.print("Enter Quantity: ");
                int qty = sc.nextInt();

                System.out.print("Enter Price: ");
                double price = sc.nextDouble();

                Order newOrder = new Order(nextId, name, item, qty, price);
                rm.addOrder(newOrder);
                System.out.println("Order added. ID is: " + nextId);
                nextId++;
            } else if (choice == 2) {
                System.out.println("\nAll Orders");
                rm.displayOrders();
            } else if (choice == 3) {
                System.out.print("Enter Order ID to update: ");
                int id = sc.nextInt();

                System.out.print("Enter new item name: ");
                sc.nextLine();
                String item = sc.nextLine();

                System.out.print("Enter new quantity: ");
                int qty = sc.nextInt();

                System.out.print("Enter new price: ");
                double price = sc.nextDouble();

                rm.updateOrder(id, item, qty, price);
            } else if (choice == 4) {
                System.out.print("Enter Order ID to delete: ");
                int id = sc.nextInt();
                rm.deleteOrder(id);
            } else if (choice == 5) {
                System.out.println("Exiting");
            } else {
                System.out.println("\n");
                System.out.println("Invalid choice");
            }
        }
    }
}
