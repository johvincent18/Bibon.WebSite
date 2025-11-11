/**
 * Bread.java - Child Class
 * Purpose: Represents bread products in the bakery
 * Demonstrates: INHERITANCE (extends Product), METHOD OVERRIDING, POLYMORPHISM
 * 
 * This is a CHILD CLASS that inherits from Product (parent class)
 */
public class Bread extends Product {
    // Additional attributes specific to Bread
    private String grainType; // white, wheat, multigrain, rye
    private boolean isSliced;
    private int loafSize; // in grams
    
    // Constructor using SUPER keyword
    public Bread(String name, double price, int quantity, String grainType, boolean isSliced, int loafSize) {
        // SUPER keyword - calls the parent class constructor
        super(name, price, quantity, "Bread");
        this.grainType = grainType;
        this.isSliced = isSliced;
        this.loafSize = loafSize;
    }
    
    // Getter methods
    public String getGrainType() {
        return grainType;
    }
    
    public boolean isSliced() {
        return isSliced;
    }
    
    public int getLoafSize() {
        return loafSize;
    }
    
    // Setter methods with validation - SELECTION STRUCTURES
    public void setGrainType(String grainType) {
        // IF-ELSE selection structure
        if (grainType != null && !grainType.trim().isEmpty()) {
            this.grainType = grainType;
        } else {
            System.out.println("Invalid grain type.");
        }
    }
    
    public void setLoafSize(int loafSize) {
        // IF-ELSE-IF selection structure
        if (loafSize < 100) {
            System.out.println("Loaf size too small. Minimum is 100g.");
        } else if (loafSize > 2000) {
            System.out.println("Loaf size too large. Maximum is 2000g.");
        } else {
            this.loafSize = loafSize;
        }
    }
    
    /**
     * METHOD OVERRIDING - Polymorphism Example 1
     * This method overrides the parent class displayInfo() method
     * Provides bread-specific information display
     */
    @Override
    public void displayInfo() {
        // Call parent method using SUPER keyword
        super.displayInfo();
        
        // Add bread-specific information
        System.out.println("Grain Type: " + grainType);
        System.out.println("Sliced: " + (isSliced ? "Yes" : "No"));
        System.out.println("Loaf Size: " + loafSize + "g");
        System.out.println("Final Price (after discount): $" + String.format("%.2f", getFinalPrice()));
    }
    
    /**
     * METHOD OVERRIDING - Polymorphism Example 2
     * Bread gets different discounts based on grain type and size
     * This overrides the parent class getDiscount() method
     */
    @Override
    public double getDiscount() {
        double discount = 0.0;
        
        // SWITCH statement - SELECTION STRUCTURE
        // Different discounts based on grain type
        switch (grainType.toLowerCase()) {
            case "white":
                discount = 0.05; // 5% discount
                break;
            case "wheat":
                discount = 0.08; // 8% discount
                break;
            case "multigrain":
                discount = 0.10; // 10% discount
                break;
            case "rye":
                discount = 0.12; // 12% discount
                break;
            case "sourdough":
                discount = 0.15; // 15% discount
                break;
            default:
                discount = 0.03; // 3% default discount
                break;
        }
        
        // Add extra discount for larger loaves - IF-ELSE-IF selection structure
        if (loafSize >= 1000) {
            discount += 0.05; // Additional 5% for large loaves
        } else if (loafSize >= 500) {
            discount += 0.03; // Additional 3% for medium loaves
        }
        
        return discount;
    }
    
    /**
     * Bread-specific method to calculate shelf life
     * Uses SELECTION STRUCTURES
     */
    public int getShelfLifeDays() {
        int shelfLife = 3; // Default 3 days
        
        // SWITCH statement for different grain types
        switch (grainType.toLowerCase()) {
            case "white":
                shelfLife = 3;
                break;
            case "wheat":
                shelfLife = 4;
                break;
            case "multigrain":
                shelfLife = 5;
                break;
            case "rye":
                shelfLife = 6;
                break;
            case "sourdough":
                shelfLife = 7;
                break;
            default:
                shelfLife = 3;
                break;
        }
        
        // Sliced bread has shorter shelf life - IF selection structure
        if (isSliced) {
            shelfLife -= 1;
        }
        
        return shelfLife;
    }
    
    /**
     * Method to check if bread is healthy option
     * Demonstrates SELECTION STRUCTURE with multiple conditions
     */
    public boolean isHealthyOption() {
        // Complex IF condition with logical operators
        if ((grainType.equalsIgnoreCase("wheat") || 
             grainType.equalsIgnoreCase("multigrain") || 
             grainType.equalsIgnoreCase("rye")) && 
            loafSize >= 400) {
            return true;
        } else {
            return false;
        }
    }
    
    /**
     * Method to calculate price per 100g
     */
    public double getPricePer100g() {
        // IF selection structure to avoid division by zero
        if (loafSize > 0) {
            return (getPrice() / loafSize) * 100;
        } else {
            return 0.0;
        }
    }
}
