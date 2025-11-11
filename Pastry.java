/**
 * Pastry.java - Child Class
 * Purpose: Represents pastry products in the bakery
 * Demonstrates: INHERITANCE (extends Product), METHOD OVERRIDING, POLYMORPHISM
 * 
 * This is a CHILD CLASS that inherits from Product (parent class)
 */
public class Pastry extends Product {
    // Additional attributes specific to Pastry
    private String type; // croissant, danish, tart, etc.
    private boolean isFilled;
    private String fillingType;
    
    // Constructor using SUPER keyword
    public Pastry(String name, double price, int quantity, String type, boolean isFilled, String fillingType) {
        // SUPER keyword - calls the parent class constructor
        super(name, price, quantity, "Pastry");
        this.type = type;
        this.isFilled = isFilled;
        this.fillingType = fillingType;
    }
    
    // Getter methods
    public String getType() {
        return type;
    }
    
    public boolean isFilled() {
        return isFilled;
    }
    
    public String getFillingType() {
        return fillingType;
    }
    
    // Setter methods with validation - SELECTION STRUCTURES
    public void setType(String type) {
        // IF-ELSE selection structure
        if (type != null && !type.trim().isEmpty()) {
            this.type = type;
        } else {
            System.out.println("Invalid pastry type.");
        }
    }
    
    public void setFillingType(String fillingType) {
        // IF-ELSE selection structure
        if (isFilled) {
            this.fillingType = fillingType;
        } else {
            System.out.println("Cannot set filling type for unfilled pastry.");
        }
    }
    
    /**
     * METHOD OVERRIDING - Polymorphism Example 1
     * This method overrides the parent class displayInfo() method
     * Provides pastry-specific information display
     */
    @Override
    public void displayInfo() {
        // Call parent method using SUPER keyword
        super.displayInfo();
        
        // Add pastry-specific information
        System.out.println("Type: " + type);
        System.out.println("Filled: " + (isFilled ? "Yes" : "No"));
        
        // IF selection structure
        if (isFilled) {
            System.out.println("Filling: " + fillingType);
        }
        
        System.out.println("Final Price (after discount): $" + String.format("%.2f", getFinalPrice()));
    }
    
    /**
     * METHOD OVERRIDING - Polymorphism Example 2
     * Pastries get different discounts based on type and filling
     * This overrides the parent class getDiscount() method
     */
    @Override
    public double getDiscount() {
        double discount = 0.0;
        
        // SWITCH statement - SELECTION STRUCTURE
        // Different discounts based on pastry type
        switch (type.toLowerCase()) {
            case "croissant":
                discount = 0.08; // 8% discount
                break;
            case "danish":
                discount = 0.10; // 10% discount
                break;
            case "tart":
                discount = 0.12; // 12% discount
                break;
            case "eclair":
                discount = 0.15; // 15% discount
                break;
            default:
                discount = 0.05; // 5% default discount
                break;
        }
        
        // Add extra discount if filled - IF selection structure
        if (isFilled) {
            discount += 0.03; // Additional 3% for filled pastries
        }
        
        return discount;
    }
    
    /**
     * Pastry-specific method to calculate calories
     * Uses SELECTION STRUCTURES
     */
    public int estimateCalories() {
        int baseCalories = 200;
        
        // SWITCH statement for different pastry types
        switch (type.toLowerCase()) {
            case "croissant":
                baseCalories = 250;
                break;
            case "danish":
                baseCalories = 300;
                break;
            case "tart":
                baseCalories = 280;
                break;
            case "eclair":
                baseCalories = 320;
                break;
            default:
                baseCalories = 200;
                break;
        }
        
        // Add calories for filling - IF selection structure
        if (isFilled) {
            baseCalories += 80;
        }
        
        return baseCalories;
    }
    
    /**
     * Method to check if pastry is breakfast suitable
     * Demonstrates SELECTION STRUCTURE
     */
    public boolean isBreakfastItem() {
        // IF-ELSE-IF selection structure
        if (type.equalsIgnoreCase("croissant")) {
            return true;
        } else if (type.equalsIgnoreCase("danish")) {
            return true;
        } else if (type.equalsIgnoreCase("muffin")) {
            return true;
        } else {
            return false;
        }
    }
}
