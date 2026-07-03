import java.util.*;

class ShoppingCart {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        // Store products and prices
        HashMap<String, Double> products = new HashMap<>();
        products.put("Laptop", 50000.0);
        products.put("Mobile", 20000.0);
        products.put("Headphones", 2000.0);
        products.put("Keyboard", 1500.0);
        products.put("Mouse", 800.0);

        // Store cart items and quantities
        HashMap<String, Integer> cart = new HashMap<>();

        int choice;

        do {
            System.out.println("\n===== ONLINE SHOPPING CART =====");
            System.out.println("1. View Products");
            System.out.println("2. Add Item to Cart");
            System.out.println("3. View Cart");
            System.out.println("4. Calculate Total Price");
            System.out.println("5. Exit");
            System.out.print("Enter your choice: ");
            choice = sc.nextInt();
            sc.nextLine();

            switch (choice) {
                case 1:
                    System.out.println("\nAvailable Products:");
                    for (Map.Entry<String, Double> item : products.entrySet()) {
                        System.out.println(item.getKey() + " - ₹" + item.getValue());
                    }
                    break;

                case 2:
                    System.out.print("Enter product name: ");
                    String product = sc.nextLine();

                    if (products.containsKey(product)) {
                        System.out.print("Enter quantity: ");
                        int qty = sc.nextInt();

                        cart.put(product,
                                cart.getOrDefault(product, 0) + qty);

                        System.out.println("Item added successfully!");
                    } else {
                        System.out.println("Product not available.");
                    }
                    break;

                case 3:
                    if (cart.isEmpty()) {
                        System.out.println("Cart is empty.");
                    } else {
                        System.out.println("\nItems in Cart:");
                        for (Map.Entry<String, Integer> item : cart.entrySet()) {
                            String name = item.getKey();
                            int qty = item.getValue();
                            double price = products.get(name);

                            System.out.println(
                                    name + " | Quantity: " + qty +
                                    " | Price: ₹" + price);
                        }
                    }
                    break;

                case 4:
                    double total = 0;

                    for (Map.Entry<String, Integer> item : cart.entrySet()) {
                        String name = item.getKey();
                        int qty = item.getValue();

                        total += products.get(name) * qty;
                    }

                    System.out.println("Total Price: ₹" + total);
                    break;

                case 5:
                    System.out.println("Thank you for shopping!");
                    break;

                default:
                    System.out.println("Invalid choice.");
            }

        } while (choice != 5);

        sc.close();
    }
}