import java.util.*;

public class ShoppingCartSystem {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        ShoppingCart cart = new ShoppingCart();

        System.out.println(" Welcome to the Online Shopping Cart System ");

        while (true) {
            System.out.println("\n1. Add Item\n2. Remove Item\n3. View Cart\n4. Total Bill\n5. Exit");
            System.out.print("Choose an option: ");
            
            int choice;
            try {
                choice = sc.nextInt();
                sc.nextLine();
            } catch (InputMismatchException e) {
                System.out.println("Please enter a valid number!");
                sc.nextLine();
                continue;
            }

            switch (choice) {
                case 1:
                    System.out.print("Enter product name: ");
                    String name = sc.nextLine();
                    System.out.print("Enter price: ");
                    double price = sc.nextDouble();
                    System.out.print("Enter quantity: ");
                    int qty = sc.nextInt();
                    sc.nextLine();
                    cart.addProduct(new Product(name, price, qty));
                    break;

                case 2:
                    System.out.print("Enter product name to remove: ");
                    String removeName = sc.nextLine();
                    cart.removeProduct(removeName);
                    break;

                case 3:
                    cart.viewCart();
                    break;

                case 4:
                    double total = cart.calculateTotal();
                    if (total > 500) {
                        double discount = total * 0.10;
                        total -= discount;
                        System.out.println("10% discount applied! You saved ₹" + discount);
                    }
                    System.out.println("Total Amount: ₹" + total);
                    break;

                case 5:
                    System.out.println("Thank you for shopping! Visit again. ");
                    sc.close();
                    return;

                default:
                    System.out.println("Invalid choice!");
            }
        }
    }
}

class Product {
    String name;
    double price;
    int quantity;

    Product(String name, double price, int quantity) {
        this.name = name;
        this.price = price;
        this.quantity = quantity;
    }

    public String toString() {
        return name + " - ₹" + price + " x " + quantity + " = ₹" + (price * quantity);
    }
}

class ShoppingCart {
    ArrayList<Product> cart = new ArrayList<>();

    void addProduct(Product p) {
        for (Product existing : cart) {
            if (existing.name.equalsIgnoreCase(p.name)) {
                existing.quantity += p.quantity;
                System.out.println(p.quantity + " more " + p.name + " added. (Now " + existing.quantity + ")");
                return;
            }
        }
        cart.add(p);
        System.out.println(p.name + " added to cart.");
    }

    void removeProduct(String name) {
        boolean removed = cart.removeIf(p -> p.name.equalsIgnoreCase(name));
        if (removed)
            System.out.println(name + " removed from cart.");
        else
            System.out.println(name + " not found in cart.");
    }

    void viewCart() {
        if (cart.isEmpty()) {
            System.out.println("Your cart is empty.");
            return;
        }
        System.out.println("\nItems in your cart:");
        for (Product p : cart)
            System.out.println(" - " + p);
    }

    double calculateTotal() {
        double total = 0;
        for (Product p : cart)
            total += p.price * p.quantity;
        return total;
    }
}
