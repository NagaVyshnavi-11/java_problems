
class Product {
    String productName;
    double price;
    private int quantity;

    // Constructor
    Product(String productName, double price, int quantity) {
        this.productName = productName;
        this.price = price;
        this.quantity = quantity;
    }

    // Add stock
    public void addStock(int quantity) {
        if (quantity > 0) {
            this.quantity += quantity;
            System.out.println(quantity + " items added successfully.");
        } else {
            System.out.println("Invalid quantity. Enter a positive value.");
        }
    }

    // Remove stock
    public void removeStock(int quantity) {
        if (quantity <= 0) {
            System.out.println("Invalid quantity.");
        } else if (quantity > this.quantity) {
            System.out.println("Not enough stock available.");
        } else {
            this.quantity -= quantity;
            System.out.println(quantity + " items removed successfully.");
        }
    }

    // Get stock
    public int getStock() {
        return quantity;
    }
}

public class Main {
    public static void main(String[] args) {

        Product p = new Product("Laptop", 50000, 10);

        System.out.println("Initial Stock: " + p.getStock());

        // Valid operations
        p.addStock(5);
        System.out.println("Stock: " + p.getStock());

        p.removeStock(3);
        System.out.println("Stock: " + p.getStock());

        // Invalid operations
        p.addStock(-2);
        p.removeStock(20);
        p.removeStock(-5);

        System.out.println("Final Stock: " + p.getStock());
    }
}
