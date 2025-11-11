/**
 * Order.java - Helper Class
 * Purpose: Manages customer orders and demonstrates polymorphism in action
 * Demonstrates: Arrays, methods, loops, polymorphism usage
 * 
 * This class shows how POLYMORPHISM works by storing different
 * product types (Cake, Pastry, Bread) in a Product array
 */
public class Order {
    private String customerName;
    private Product[] items; // POLYMORPHISM - can hold Cake, Pastry, or Bread objects
    private int itemCount;
    private static final int MAX_ITEMS = 50;
    
    // Constructor
    public Order(String customerName) {
        this.customerName = customerName;
        this.items = new Product[MAX_ITEMS];
        this.itemCount = 0;
    }
    
    // Getter methods
    public String getCustomerName() {
        return customerName;
    }
    
    public int getItemCount() {
        return itemCount;
    }
    
    /**
     * Add item to order - demonstrates POLYMORPHISM
     * Can accept any Product type (Cake, Pastry, Bread)
     */
    public boolean addItem(Product product) {
        // IF-ELSE selection structure
        if (itemCount < MAX_ITEMS) {
            items[itemCount] = product;
            itemCount++;
            System.out.println("Added " + product.getName() + " to order.");
            return true;
        } else {
            System.out.println("Order is full. Cannot add more items.");
            return false;
        }
    }
    
    /**
     * Display all items in order
     * Demonstrates POLYMORPHISM - displayInfo() behaves differently
     * for each product type (Cake, Pastry, Bread)
     * Uses FOR LOOP
     */
    public void displayOrder() {
        System.out.println("\n╔════════════════════════════════════════╗");
        System.out.println("║         ORDER DETAILS                  ║");
        System.out.println("╚════════════════════════════════════════╝");
        System.out.println("Customer: " + customerName);
        System.out.println("Total Items: " + itemCount);
        
        // IF selection structure
        if (itemCount == 0) {
            System.out.println("No items in order.");
            return;
        }
        
        // FOR LOOP - iterates through all items
        for (int i = 0; i < itemCount; i++) {
            System.out.println("\n--- Item " + (i + 1) + " ---");
            // POLYMORPHISM in action - calls the appropriate displayInfo()
            // based on the actual object type (Cake, Pastry, or Bread)
            items[i].displayInfo();
        }
    }
    
    /**
     * Calculate total order cost
     * Demonstrates FOR LOOP and polymorphism
     */
    public double calculateTotal() {
        double total = 0.0;
        
        // FOR LOOP - iterates through all items
        for (int i = 0; i < itemCount; i++) {
            // POLYMORPHISM - getFinalPrice() works for all product types
            total += items[i].getFinalPrice() * items[i].getQuantity();
        }
        
        return total;
    }
    
    /**
     * Calculate total discount amount
     * Demonstrates FOR LOOP and polymorphism
     */
    public double calculateTotalDiscount() {
        double totalDiscount = 0.0;
        
        // FOR LOOP - iterates through all items
        for (int i = 0; i < itemCount; i++) {
            double originalPrice = items[i].getPrice() * items[i].getQuantity();
            double finalPrice = items[i].getFinalPrice() * items[i].getQuantity();
            totalDiscount += (originalPrice - finalPrice);
        }
        
        return totalDiscount;
    }
    
    /**
     * Display order summary with totals
     * Demonstrates method calls and formatting
     */
    public void displaySummary() {
        System.out.println("\n╔════════════════════════════════════════╗");
        System.out.println("║         ORDER SUMMARY                  ║");
        System.out.println("╚════════════════════════════════════════╝");
        System.out.println("Customer: " + customerName);
        System.out.println("Total Items: " + itemCount);
        System.out.println("Total Discount: $" + String.format("%.2f", calculateTotalDiscount()));
        System.out.println("Total Amount: $" + String.format("%.2f", calculateTotal()));
        System.out.println("═══════════════════════════════════════════");
    }
    
    /**
     * Count items by category
     * Demonstrates FOR LOOP and SELECTION STRUCTURE
     */
    public void displayCategorySummary() {
        int cakeCount = 0;
        int pastryCount = 0;
        int breadCount = 0;
        
        // FOR LOOP to count each category
        for (int i = 0; i < itemCount; i++) {
            // SWITCH statement - SELECTION STRUCTURE
            switch (items[i].getCategory()) {
                case "Cake":
                    cakeCount++;
                    break;
                case "Pastry":
                    pastryCount++;
                    break;
                case "Bread":
                    breadCount++;
                    break;
            }
        }
        
        System.out.println("\n--- Category Summary ---");
        System.out.println("Cakes: " + cakeCount);
        System.out.println("Pastries: " + pastryCount);
        System.out.println("Breads: " + breadCount);
    }
    
    /**
     * Find most expensive item
     * Demonstrates FOR LOOP and comparison logic
     */
    public Product findMostExpensiveItem() {
        // IF selection structure - check if order is empty
        if (itemCount == 0) {
            return null;
        }
        
        Product mostExpensive = items[0];
        
        // FOR LOOP to find most expensive item
        for (int i = 1; i < itemCount; i++) {
            // IF selection structure for comparison
            if (items[i].getPrice() > mostExpensive.getPrice()) {
                mostExpensive = items[i];
            }
        }
        
        return mostExpensive;
    }
}
