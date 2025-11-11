import java.util.Scanner;

/**
 * BakerySystem.java - Main Application Class
 * Purpose: Main entry point for the Bakery Order Management System
 * Demonstrates: All required concepts including loops, selection structures,
 *               polymorphism, inheritance, methods, and classes
 * 
 * Author: [Your Name]
 * Student ID: [Your ID]
 * Course: [Your Course]
 * Date: November 11, 2025
 */
public class BakerySystem {
    // Class-level variables
    private static Scanner scanner = new Scanner(System.in);
    private static Product[] inventory = new Product[100]; // POLYMORPHISM - holds all product types
    private static int inventoryCount = 0;
    private static Order currentOrder = null;
    
    /**
     * Main method - program entry point
     */
    public static void main(String[] args) {
        System.out.println("╔═══════════════════════════════════════════════╗");
        System.out.println("║   WELCOME TO BAKERY ORDER MANAGEMENT SYSTEM   ║");
        System.out.println("╚═══════════════════════════════════════════════╝");
        
        // Initialize sample inventory
        initializeInventory();
        
        // Main program loop - DO-WHILE LOOP
        boolean running = true;
        do {
            displayMainMenu();
            int choice = getIntInput("Enter your choice: ");
            
            // SWITCH statement - SELECTION STRUCTURE for menu navigation
            switch (choice) {
                case 1:
                    viewInventory();
                    break;
                case 2:
                    addProductToInventory();
                    break;
                case 3:
                    createNewOrder();
                    break;
                case 4:
                    addItemToOrder();
                    break;
                case 5:
                    viewCurrentOrder();
                    break;
                case 6:
                    completeOrder();
                    break;
                case 7:
                    searchProduct();
                    break;
                case 8:
                    displayStatistics();
                    break;
                case 9:
                    System.out.println("\nThank you for using Bakery Management System!");
                    running = false;
                    break;
                default:
                    System.out.println("Invalid choice. Please try again.");
            }
            
            // IF selection structure
            if (running) {
                System.out.println("\nPress Enter to continue...");
                scanner.nextLine();
            }
            
        } while (running); // DO-WHILE LOOP - runs at least once
        
        scanner.close();
    }
    
    /**
     * Display main menu
     * Demonstrates method organization
     */
    private static void displayMainMenu() {
        System.out.println("\n╔═══════════════════════════════════════════════╗");
        System.out.println("║              MAIN MENU                        ║");
        System.out.println("╠═══════════════════════════════════════════════╣");
        System.out.println("║  1. View Inventory                            ║");
        System.out.println("║  2. Add Product to Inventory                  ║");
        System.out.println("║  3. Create New Order                          ║");
        System.out.println("║  4. Add Item to Current Order                 ║");
        System.out.println("║  5. View Current Order                        ║");
        System.out.println("║  6. Complete Order                            ║");
        System.out.println("║  7. Search Product                            ║");
        System.out.println("║  8. Display Statistics                        ║");
        System.out.println("║  9. Exit                                      ║");
        System.out.println("╚═══════════════════════════════════════════════╝");
    }
    
    /**
     * Initialize sample inventory
     * Demonstrates POLYMORPHISM - storing different object types in same array
     * Uses FOR LOOP
     */
    private static void initializeInventory() {
        // Create sample Cake objects
        inventory[inventoryCount++] = new Cake("Chocolate Cake", 25.99, 10, "Chocolate", 2, true);
        inventory[inventoryCount++] = new Cake("Vanilla Cake", 22.99, 15, "Vanilla", 1, false);
        inventory[inventoryCount++] = new Cake("Red Velvet Cake", 28.99, 8, "Red Velvet", 3, true);
        
        // Create sample Pastry objects
        inventory[inventoryCount++] = new Pastry("Croissant", 3.99, 25, "Croissant", false, "None");
        inventory[inventoryCount++] = new Pastry("Chocolate Danish", 4.99, 20, "Danish", true, "Chocolate");
        inventory[inventoryCount++] = new Pastry("Fruit Tart", 5.99, 12, "Tart", true, "Mixed Fruit");
        
        // Create sample Bread objects
        inventory[inventoryCount++] = new Bread("White Bread", 3.49, 30, "White", true, 500);
        inventory[inventoryCount++] = new Bread("Whole Wheat Bread", 4.49, 25, "Wheat", true, 600);
        inventory[inventoryCount++] = new Bread("Sourdough", 5.99, 15, "Sourdough", false, 800);
        
        System.out.println("✓ Inventory initialized with " + inventoryCount + " products.");
    }
    
    /**
     * View all inventory items
     * Demonstrates FOR LOOP and POLYMORPHISM
     */
    private static void viewInventory() {
        System.out.println("\n╔═══════════════════════════════════════════════╗");
        System.out.println("║           INVENTORY LIST                      ║");
        System.out.println("╚═══════════════════════════════════════════════╝");
        
        // IF-ELSE selection structure
        if (inventoryCount == 0) {
            System.out.println("Inventory is empty.");
            return;
        }
        
        // FOR LOOP - iterates through inventory
        for (int i = 0; i < inventoryCount; i++) {
            System.out.println("\n[" + (i + 1) + "]");
            // POLYMORPHISM - displayInfo() behaves differently for each type
            inventory[i].displayInfo();
        }
        
        System.out.println("\nTotal Products: " + inventoryCount);
    }
    
    /**
     * Add new product to inventory
     * Demonstrates SELECTION STRUCTURES and object creation
     */
    private static void addProductToInventory() {
        System.out.println("\n╔═══════════════════════════════════════════════╗");
        System.out.println("║         ADD PRODUCT TO INVENTORY              ║");
        System.out.println("╚═══════════════════════════════════════════════╝");
        
        // IF selection structure - check if inventory is full
        if (inventoryCount >= inventory.length) {
            System.out.println("Inventory is full!");
            return;
        }
        
        System.out.println("Select product type:");
        System.out.println("1. Cake");
        System.out.println("2. Pastry");
        System.out.println("3. Bread");
        
        int type = getIntInput("Enter choice: ");
        
        // Get common attributes
        System.out.print("Enter product name: ");
        String name = scanner.nextLine();
        double price = getDoubleInput("Enter price: $");
        int quantity = getIntInput("Enter quantity: ");
        
        // SWITCH statement - SELECTION STRUCTURE for product type
        switch (type) {
            case 1: // Cake
                System.out.print("Enter flavor: ");
                String flavor = scanner.nextLine();
                int layers = getIntInput("Enter number of layers: ");
                System.out.print("Has custom design? (yes/no): ");
                boolean hasDesign = scanner.nextLine().equalsIgnoreCase("yes");
                
                // POLYMORPHISM - storing Cake object in Product array
                inventory[inventoryCount++] = new Cake(name, price, quantity, flavor, layers, hasDesign);
                System.out.println("✓ Cake added successfully!");
                break;
                
            case 2: // Pastry
                System.out.print("Enter pastry type (croissant/danish/tart/eclair): ");
                String pastryType = scanner.nextLine();
                System.out.print("Is filled? (yes/no): ");
                boolean isFilled = scanner.nextLine().equalsIgnoreCase("yes");
                String filling = "None";
                
                // IF selection structure
                if (isFilled) {
                    System.out.print("Enter filling type: ");
                    filling = scanner.nextLine();
                }
                
                // POLYMORPHISM - storing Pastry object in Product array
                inventory[inventoryCount++] = new Pastry(name, price, quantity, pastryType, isFilled, filling);
                System.out.println("✓ Pastry added successfully!");
                break;
                
            case 3: // Bread
                System.out.print("Enter grain type (white/wheat/multigrain/rye/sourdough): ");
                String grainType = scanner.nextLine();
                System.out.print("Is sliced? (yes/no): ");
                boolean isSliced = scanner.nextLine().equalsIgnoreCase("yes");
                int loafSize = getIntInput("Enter loaf size (grams): ");
                
                // POLYMORPHISM - storing Bread object in Product array
                inventory[inventoryCount++] = new Bread(name, price, quantity, grainType, isSliced, loafSize);
                System.out.println("✓ Bread added successfully!");
                break;
                
            default:
                System.out.println("Invalid product type!");
        }
    }
    
    /**
     * Create new order
     * Demonstrates object creation and validation
     */
    private static void createNewOrder() {
        System.out.println("\n╔═══════════════════════════════════════════════╗");
        System.out.println("║           CREATE NEW ORDER                    ║");
        System.out.println("╚═══════════════════════════════════════════════╝");
        
        // IF-ELSE selection structure
        if (currentOrder != null) {
            System.out.println("Warning: There is already an active order.");
            System.out.print("Do you want to discard it and create new? (yes/no): ");
            String response = scanner.nextLine();
            
            // IF selection structure
            if (!response.equalsIgnoreCase("yes")) {
                System.out.println("Order creation cancelled.");
                return;
            }
        }
        
        System.out.print("Enter customer name: ");
        String customerName = scanner.nextLine();
        
        // Validate customer name - WHILE LOOP for input validation
        while (customerName.trim().isEmpty()) {
            System.out.println("Customer name cannot be empty!");
            System.out.print("Enter customer name: ");
            customerName = scanner.nextLine();
        }
        
        currentOrder = new Order(customerName);
        System.out.println("✓ Order created for " + customerName);
    }
    
    /**
     * Add item to current order
     * Demonstrates POLYMORPHISM and LOOPS
     */
    private static void addItemToOrder() {
        System.out.println("\n╔═══════════════════════════════════════════════╗");
        System.out.println("║         ADD ITEM TO ORDER                     ║");
        System.out.println("╚═══════════════════════════════════════════════╝");
        
        // IF-ELSE selection structure
        if (currentOrder == null) {
            System.out.println("No active order. Please create an order first.");
            return;
        }
        
        // IF-ELSE selection structure
        if (inventoryCount == 0) {
            System.out.println("Inventory is empty!");
            return;
        }
        
        // Display available products - FOR LOOP
        System.out.println("\nAvailable Products:");
        for (int i = 0; i < inventoryCount; i++) {
            System.out.println("[" + (i + 1) + "] " + inventory[i].getName() + 
                             " - $" + String.format("%.2f", inventory[i].getPrice()) +
                             " (Stock: " + inventory[i].getQuantity() + ")");
        }
        
        int choice = getIntInput("\nSelect product number (0 to cancel): ");
        
        // IF-ELSE-IF selection structure for validation
        if (choice == 0) {
            System.out.println("Cancelled.");
            return;
        } else if (choice < 1 || choice > inventoryCount) {
            System.out.println("Invalid product number!");
            return;
        }
        
        Product selectedProduct = inventory[choice - 1];
        
        // Check stock availability - IF-ELSE selection structure
        if (!selectedProduct.isInStock()) {
            System.out.println("Sorry, this product is out of stock!");
            return;
        }
        
        int orderQuantity = getIntInput("Enter quantity: ");
        
        // Validate quantity - IF-ELSE selection structure
        if (orderQuantity <= 0) {
            System.out.println("Invalid quantity!");
            return;
        } else if (orderQuantity > selectedProduct.getQuantity()) {
            System.out.println("Insufficient stock! Available: " + selectedProduct.getQuantity());
            return;
        }
        
        // Create a copy of the product for the order with requested quantity
        Product orderItem = null;
        
        // POLYMORPHISM - check actual type and create appropriate object
        if (selectedProduct instanceof Cake) {
            Cake cake = (Cake) selectedProduct;
            orderItem = new Cake(cake.getName(), cake.getPrice(), orderQuantity, 
                               cake.getFlavor(), cake.getLayers(), cake.hasCustomDesign());
        } else if (selectedProduct instanceof Pastry) {
            Pastry pastry = (Pastry) selectedProduct;
            orderItem = new Pastry(pastry.getName(), pastry.getPrice(), orderQuantity,
                                 pastry.getType(), pastry.isFilled(), pastry.getFillingType());
        } else if (selectedProduct instanceof Bread) {
            Bread bread = (Bread) selectedProduct;
            orderItem = new Bread(bread.getName(), bread.getPrice(), orderQuantity,
                                bread.getGrainType(), bread.isSliced(), bread.getLoafSize());
        }
        
        // Add to order and reduce inventory
        currentOrder.addItem(orderItem);
        selectedProduct.reduceQuantity(orderQuantity);
        System.out.println("✓ Item added to order!");
    }
    
    /**
     * View current order
     * Demonstrates method calls and polymorphism
     */
    private static void viewCurrentOrder() {
        // IF-ELSE selection structure
        if (currentOrder == null) {
            System.out.println("No active order.");
            return;
        }
        
        // POLYMORPHISM - displayOrder() uses polymorphic displayInfo()
        currentOrder.displayOrder();
        currentOrder.displayCategorySummary();
        currentOrder.displaySummary();
    }
    
    /**
     * Complete current order
     * Demonstrates method calls and object cleanup
     */
    private static void completeOrder() {
        // IF-ELSE selection structure
        if (currentOrder == null) {
            System.out.println("No active order.");
            return;
        }
        
        // IF-ELSE selection structure
        if (currentOrder.getItemCount() == 0) {
            System.out.println("Order is empty. Add items before completing.");
            return;
        }
        
        System.out.println("\n╔═══════════════════════════════════════════════╗");
        System.out.println("║           COMPLETE ORDER                      ║");
        System.out.println("╚═══════════════════════════════════════════════╝");
        
        currentOrder.displaySummary();
        
        System.out.print("\nConfirm order completion? (yes/no): ");
        String confirm = scanner.nextLine();
        
        // IF-ELSE selection structure
        if (confirm.equalsIgnoreCase("yes")) {
            System.out.println("\n✓ Order completed successfully!");
            System.out.println("Thank you, " + currentOrder.getCustomerName() + "!");
            currentOrder = null; // Clear current order
        } else {
            System.out.println("Order completion cancelled.");
        }
    }
    
    /**
     * Search for product by name
     * Demonstrates FOR LOOP and string comparison
     */
    private static void searchProduct() {
        System.out.println("\n╔═══════════════════════════════════════════════╗");
        System.out.println("║           SEARCH PRODUCT                      ║");
        System.out.println("╚═══════════════════════════════════════════════╝");
        
        System.out.print("Enter product name to search: ");
        String searchTerm = scanner.nextLine().toLowerCase();
        
        boolean found = false;
        int matchCount = 0;
        
        // FOR LOOP to search through inventory
        for (int i = 0; i < inventoryCount; i++) {
            // IF selection structure - check if name contains search term
            if (inventory[i].getName().toLowerCase().contains(searchTerm)) {
                // IF selection structure - print header only once
                if (!found) {
                    System.out.println("\nSearch Results:");
                    found = true;
                }
                
                System.out.println("\n[" + (i + 1) + "]");
                inventory[i].displayInfo();
                matchCount++;
            }
        }
        
        // IF-ELSE selection structure
        if (!found) {
            System.out.println("No products found matching '" + searchTerm + "'");
        } else {
            System.out.println("\nTotal matches: " + matchCount);
        }
    }
    
    /**
     * Display inventory statistics
     * Demonstrates LOOPS, calculations, and polymorphism
     */
    private static void displayStatistics() {
        System.out.println("\n╔═══════════════════════════════════════════════╗");
        System.out.println("║         INVENTORY STATISTICS                  ║");
        System.out.println("╚═══════════════════════════════════════════════╝");
        
        // IF selection structure
        if (inventoryCount == 0) {
            System.out.println("No products in inventory.");
            return;
        }
        
        int totalQuantity = 0;
        double totalValue = 0.0;
        int cakeCount = 0, pastryCount = 0, breadCount = 0;
        
        // FOR LOOP to calculate statistics
        for (int i = 0; i < inventoryCount; i++) {
            totalQuantity += inventory[i].getQuantity();
            totalValue += inventory[i].calculateTotalValue();
            
            // SWITCH statement - SELECTION STRUCTURE
            switch (inventory[i].getCategory()) {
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
        
        System.out.println("Total Products: " + inventoryCount);
        System.out.println("Total Quantity: " + totalQuantity);
        System.out.println("Total Inventory Value: $" + String.format("%.2f", totalValue));
        System.out.println("\nProduct Categories:");
        System.out.println("  Cakes: " + cakeCount);
        System.out.println("  Pastries: " + pastryCount);
        System.out.println("  Breads: " + breadCount);
        
        // Find most expensive product
        Product mostExpensive = inventory[0];
        // FOR LOOP to find most expensive
        for (int i = 1; i < inventoryCount; i++) {
            // IF selection structure
            if (inventory[i].getPrice() > mostExpensive.getPrice()) {
                mostExpensive = inventory[i];
            }
        }
        
        System.out.println("\nMost Expensive Product: " + mostExpensive.getName() + 
                         " ($" + String.format("%.2f", mostExpensive.getPrice()) + ")");
    }
    
    /**
     * Helper method to get integer input with validation
     * Demonstrates WHILE LOOP for input validation
     */
    private static int getIntInput(String prompt) {
        int value = 0;
        boolean valid = false;
        
        // WHILE LOOP - continues until valid input is received
        while (!valid) {
            try {
                System.out.print(prompt);
                value = Integer.parseInt(scanner.nextLine());
                valid = true;
            } catch (NumberFormatException e) {
                System.out.println("Invalid input! Please enter a number.");
            }
        }
        
        return value;
    }
    
    /**
     * Helper method to get double input with validation
     * Demonstrates WHILE LOOP for input validation
     */
    private static double getDoubleInput(String prompt) {
        double value = 0.0;
        boolean valid = false;
        
        // WHILE LOOP - continues until valid input is received
        while (!valid) {
            try {
                System.out.print(prompt);
                value = Double.parseDouble(scanner.nextLine());
                
                // IF-ELSE selection structure for validation
                if (value >= 0) {
                    valid = true;
                } else {
                    System.out.println("Value must be positive!");
                }
            } catch (NumberFormatException e) {
                System.out.println("Invalid input! Please enter a valid number.");
            }
        }
        
        return value;
    }
}
