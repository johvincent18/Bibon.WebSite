/**
 * Product.java - Parent Class
 * Purpose: Base class for all bakery products
 * Demonstrates: Encapsulation, inheritance foundation, polymorphism base
 * 
 * This is the PARENT CLASS in our inheritance hierarchy.
 * All bakery items (Cake, Pastry, Bread) inherit from this class.
 */
public class Product {
    // Private attributes - demonstrating ENCAPSULATION
    private String name;
    private double price;
    private int quantity;
    private String category;
    
    // Constructor with parameters
    public Product(String name, double price, int quantity, String category) {
        this.name = name;
        this.price = price;
        this.quantity = quantity;
        this.category = category;
    }
    
    // Default constructor
    public Product() {
        this.name = "Unknown";
        this.price = 0.0;
        this.quantity = 0;
        this.category = "General";
    }
    
    // Getter methods - public access to private attributes
    public String getName() {
        return name;
    }
    
    public double getPrice() {
        return price;
    }
    
    public int getQuantity() {
        return quantity;
    }
    
    public String getCategory() {
        return category;
    }
    
    // Setter methods with validation - demonstrating SELECTION STRUCTURES
    public void setName(String name) {
        // IF-ELSE selection structure for validation
        if (name != null && !name.trim().isEmpty()) {
            this.name = name;
        } else {
            System.out.println("Invalid name. Name cannot be empty.");
        }
    }
    
    public void setPrice(double price) {
        // IF-ELSE selection structure for validation
        if (price >= 0) {
            this.price = price;
        } else {
            System.out.println("Invalid price. Price must be positive.");
        }
    }
    
    public void setQuantity(int quantity) {
        // IF-ELSE selection structure for validation
        if (quantity >= 0) {
            this.quantity = quantity;
        } else {
            System.out.println("Invalid quantity. Quantity cannot be negative.");
        }
    }
    
    // Method to calculate total value
    public double calculateTotalValue() {
        return price * quantity;
    }
    
    // Method to check stock availability - SELECTION STRUCTURE
    public boolean isInStock() {
        // IF-ELSE selection structure
        if (quantity > 0) {
            return true;
        } else {
            return false;
        }
    }
    
    // Method to reduce quantity (when selling)
    public boolean reduceQuantity(int amount) {
        // IF-ELSE selection structure for validation
        if (amount > 0 && amount <= quantity) {
            quantity -= amount;
            return true;
        } else {
            System.out.println("Cannot reduce quantity. Invalid amount or insufficient stock.");
            return false;
        }
    }
    
    // Method to add quantity (when restocking)
    public void addQuantity(int amount) {
        // IF selection structure for validation
        if (amount > 0) {
            quantity += amount;
            System.out.println("Added " + amount + " units. New quantity: " + quantity);
        } else {
            System.out.println("Invalid amount. Cannot add negative quantity.");
        }
    }
    
    /**
     * displayInfo() - Method to be OVERRIDDEN by child classes
     * This demonstrates POLYMORPHISM - each child class will provide
     * its own implementation of this method
     */
    public void displayInfo() {
        System.out.println("\n=== Product Information ===");
        System.out.println("Name: " + name);
        System.out.println("Category: " + category);
        System.out.println("Price: $" + String.format("%.2f", price));
        System.out.println("Quantity: " + quantity);
        System.out.println("Total Value: $" + String.format("%.2f", calculateTotalValue()));
        System.out.println("Stock Status: " + (isInStock() ? "Available" : "Out of Stock"));
    }
    
    /**
     * getDiscount() - Method to be OVERRIDDEN by child classes
     * This demonstrates POLYMORPHISM - different products have different discounts
     */
    public double getDiscount() {
        return 0.0; // Base class has no discount
    }
    
    /**
     * getFinalPrice() - Calculates price after discount
     * Uses the polymorphic getDiscount() method
     */
    public double getFinalPrice() {
        return price - (price * getDiscount());
    }
}
