/**
 * Cake.java - Child Class
 * Purpose: Represents cake products in the bakery
 * Demonstrates: INHERITANCE (extends Product), METHOD OVERRIDING, POLYMORPHISM
 * 
 * This is a CHILD CLASS that inherits from Product (parent class)
 */
public class Cake extends Product {
    // Additional attributes specific to Cake
    private String flavor;
    private int layers;
    private boolean hasCustomDesign;
    
    // Constructor using SUPER keyword to call parent constructor
    public Cake(String name, double price, int quantity, String flavor, int layers, boolean hasCustomDesign) {
        // SUPER keyword - calls the parent class constructor
        super(name, price, quantity, "Cake");
        this.flavor = flavor;
        this.layers = layers;
        this.hasCustomDesign = hasCustomDesign;
    }
    
    // Getter methods for cake-specific attributes
    public String getFlavor() {
        return flavor;
    }
    
    public int getLayers() {
        return layers;
    }
    
    public boolean hasCustomDesign() {
        return hasCustomDesign;
    }
    
    // Setter methods with validation - SELECTION STRUCTURES
    public void setFlavor(String flavor) {
        // IF-ELSE selection structure
        if (flavor != null && !flavor.trim().isEmpty()) {
            this.flavor = flavor;
        } else {
            System.out.println("Invalid flavor.");
        }
    }
    
    public void setLayers(int layers) {
        // IF-ELSE-IF selection structure
        if (layers < 1) {
            System.out.println("Cake must have at least 1 layer.");
        } else if (layers > 10) {
            System.out.println("Too many layers! Maximum is 10.");
        } else {
            this.layers = layers;
        }
    }
    
    /**
     * METHOD OVERRIDING - Polymorphism Example 1
     * This method overrides the parent class displayInfo() method
     * Provides cake-specific information display
     */
    @Override
    public void displayInfo() {
        // Call parent method using SUPER keyword
        super.displayInfo();
        
        // Add cake-specific information
        System.out.println("Flavor: " + flavor);
        System.out.println("Layers: " + layers);
        System.out.println("Custom Design: " + (hasCustomDesign ? "Yes" : "No"));
        System.out.println("Final Price (after discount): $" + String.format("%.2f", getFinalPrice()));
    }
    
    /**
     * METHOD OVERRIDING - Polymorphism Example 2
     * Cakes get different discounts based on layers
     * This overrides the parent class getDiscount() method
     */
    @Override
    public double getDiscount() {
        // SWITCH statement - SELECTION STRUCTURE
        // Different discounts based on number of layers
        switch (layers) {
            case 1:
                return 0.05; // 5% discount for single layer
            case 2:
                return 0.10; // 10% discount for two layers
            case 3:
                return 0.15; // 15% discount for three layers
            default:
                // IF-ELSE selection for custom design
                if (hasCustomDesign) {
                    return 0.20; // 20% discount for multi-layer custom cakes
                } else {
                    return 0.12; // 12% discount for other cakes
                }
        }
    }
    
    /**
     * Cake-specific method to calculate preparation time
     * Uses SELECTION STRUCTURES
     */
    public int calculatePrepTime() {
        int baseTime = 30; // Base preparation time in minutes
        
        // IF-ELSE-IF selection structure
        if (layers == 1) {
            baseTime = 30;
        } else if (layers == 2) {
            baseTime = 45;
        } else if (layers >= 3) {
            baseTime = 60;
        }
        
        // Add extra time for custom design
        if (hasCustomDesign) {
            baseTime += 30;
        }
        
        return baseTime;
    }
    
    /**
     * Method to check if cake is suitable for events
     * Demonstrates SELECTION STRUCTURE with multiple conditions
     */
    public boolean isSuitableForEvents() {
        // Complex IF condition with logical operators
        if (layers >= 2 && hasCustomDesign && getQuantity() > 0) {
            return true;
        } else {
            return false;
        }
    }
}
