class Product {
    String productName;
    double price;
    private int quantity;

    void addStock(int amount) {
        if (amount > 0) {
            quantity += amount;
            System.out.println("Stock Added");
        }
    }

    void removeStock(int amount) {
        if (amount > 0 && amount <= quantity) {
            quantity -= amount;
            System.out.println("Stock Removed");
        } else {
            System.out.println("Invalid Stock");
        }
    }

    int getStock() {
        return quantity;
    }

    public static void main(String[] args) {

        Product p = new Product();

        p.productName = "Laptop";
        p.price = 50000;

        p.addStock(10);
        p.removeStock(3);

        System.out.println("Product: " + p.productName);
        System.out.println("Price: " + p.price);
        System.out.println("Available Stock: " + p.getStock());
    }
}