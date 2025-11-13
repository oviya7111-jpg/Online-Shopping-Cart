import java.util.*;

public class Main {
    public static void main(String[] args) {
        ArrayList<String> cartItems = new ArrayList<>();
        ArrayList<Double> cartPrices = new ArrayList<>();
        Scanner sc = new Scanner(System.in);
        int choice;

        while (true) {
            System.out.println("\n--- Online Shopping Cart ---");
            System.out.println("1. Add Item");
            System.out.println("2. Remove Item");
            System.out.println("3. Search Item");
            System.out.println("4. Display Cart & Total Cost");
            System.out.println("5. Exit");
            System.out.print("Enter your choice: ");
            choice = sc.nextInt();
            sc.nextLine();

            if (choice == 1) {
                System.out.print("Enter item name to add: ");
                String item = sc.nextLine();
                System.out.print("Enter price of the item: $");
                double price = sc.nextDouble();
                sc.nextLine();
                cartItems.add(item);
                cartPrices.add(price);
                System.out.println(item + " added to cart. Price: $" + price);

            } else if (choice == 2) {
                System.out.print("Enter item name to remove: ");
                String item = sc.nextLine();
                int index = cartItems.indexOf(item);
                if (index != -1) {
                    cartItems.remove(index);
                    cartPrices.remove(index);
                    System.out.println(item + " removed from cart.");
                } else {
                    System.out.println("Item not found in cart.");
                }

            } else if (choice == 3) {
                System.out.print("Enter item name to search: ");
                String item = sc.nextLine();
                int index = cartItems.indexOf(item);
                if (index != -1) {
                    System.out.println(item + " is in the cart. Price: $" + cartPrices.get(index));
                } else {
                    System.out.println(item + " is not in the cart.");
                }

            } else if (choice == 4) {
                if (cartItems.isEmpty()) {
                    System.out.println("Cart is empty.");
                } else {
                    double total = 0;
                    System.out.println("\nItems in cart:");
                    for (int i = 0; i < cartItems.size(); i++) {
                        System.out.println("- " + cartItems.get(i) + " : $" + cartPrices.get(i));
                        total += cartPrices.get(i);
                    }
                    System.out.println("Total: $" + total);
                }

            } else if (choice == 5) {
                System.out.println("Thank you! for Shopping");
                break;
            } else {
                System.out.println("Invalid choice.");
            }
        }
        sc.close();
    }
}