# BAKERY ORDER MANAGEMENT SYSTEM
## Project Abstract

**Student Name:** [Your Name]  
**Student ID:** [Your Student ID]  
**Course:** [Your Course Code and Name]  
**Date:** November 11, 2025

---

## 1. PROJECT TITLE AND OVERVIEW

**Title:** Bakery Order Management System

The Bakery Order Management System is a comprehensive Java-based console application designed to streamline bakery operations through efficient inventory management and order processing. This system provides an intuitive interface for managing various bakery products including cakes, pastries, and breads, while facilitating customer order creation and completion.

The application demonstrates advanced object-oriented programming principles by implementing a robust class hierarchy with inheritance and polymorphism. It allows bakery staff to maintain product inventory, track stock levels, create customer orders, and generate detailed order summaries with automatic discount calculations. The system features real-time inventory updates, product search capabilities, and comprehensive statistical reporting.

Built entirely in Java without database dependencies, the system utilizes in-memory data structures to store and manage information, making it lightweight, fast, and easy to deploy. The application showcases professional software development practices including proper encapsulation, code documentation, and user-friendly interface design.

---

## 2. SCOPE AND OBJECTIVES

### Problems Solved

The Bakery Order Management System addresses several key operational challenges faced by bakery businesses:

1. **Inventory Management:** Eliminates manual tracking of product stock levels by providing automated inventory monitoring with real-time updates when orders are placed.

2. **Order Processing:** Streamlines the order creation process by allowing staff to quickly select products, specify quantities, and generate detailed order summaries with automatic price calculations.

3. **Pricing Complexity:** Automatically calculates product-specific discounts based on product type, characteristics (layers, grain type, filling), and applies them to final pricing.

4. **Product Organization:** Categorizes diverse bakery products (cakes, pastries, breads) with their unique attributes while maintaining a unified management interface.

5. **Business Intelligence:** Provides instant access to inventory statistics, product valuations, and category distributions to support business decisions.

### Intended Users

The system is designed for:
- **Bakery Staff:** Front-line employees who process customer orders and manage daily inventory
- **Bakery Managers:** Supervisors who need to monitor inventory levels and product statistics
- **Small Bakery Owners:** Business owners seeking an affordable, database-free solution for order management
- **Students/Learners:** Individuals studying object-oriented programming concepts in Java

### Main Features and Functionalities

1. **Inventory Management**
   - View complete product inventory with detailed information
   - Add new products (cakes, pastries, breads) with specific attributes
   - Automatic stock level tracking and updates
   - Product search functionality by name
   - Real-time inventory statistics and valuations

2. **Order Processing**
   - Create customer orders with personalized customer names
   - Add multiple items to orders with quantity specification
   - View detailed order information with product details
   - Calculate total costs with automatic discount application
   - Complete orders with confirmation and inventory updates

3. **Product-Specific Features**
   - **Cakes:** Track flavor, layers, custom design status, preparation time
   - **Pastries:** Manage type, filling status, calorie estimation, breakfast suitability
   - **Breads:** Monitor grain type, slicing status, loaf size, shelf life calculation

4. **Discount System**
   - Automatic discount calculation based on product characteristics
   - Different discount rates for different product types and attributes
   - Transparent display of original and discounted prices

5. **Reporting and Analytics**
   - Inventory statistics with total quantities and values
   - Category-wise product distribution
   - Most expensive product identification
   - Order summaries with discount breakdowns

### System Limitations

The system does NOT include the following features:

1. **No Database Persistence:** Data is stored in memory only and is lost when the program terminates. No file or database storage is implemented.

2. **No Multi-User Support:** The system is designed for single-user operation and does not support concurrent access or user authentication.

3. **No Payment Processing:** The system calculates order totals but does not process actual payments or integrate with payment gateways.

4. **No Order History:** Past orders are not saved or retrievable after completion.

5. **No Graphical User Interface:** The system operates entirely through console/terminal interface without GUI components.

6. **No Reporting Export:** Statistics and reports cannot be exported to external formats (PDF, Excel, etc.).

7. **No Customer Database:** Customer information is not stored beyond the current order session.

8. **No Advanced Inventory Features:** No automatic reordering, supplier management, or expiration date tracking.

---

## 3. SYSTEM FUNCTIONALITY

### Detailed Feature Explanation

**A. Inventory Viewing and Management**

The system maintains a comprehensive inventory of bakery products stored in a polymorphic array that can hold different product types (Cake, Pastry, Bread). Users can view all products with complete details including name, category, price, quantity, stock status, and calculated discounts. Each product type displays its unique attributes—cakes show flavor and layers, pastries display filling information, and breads indicate grain type and size.

Adding products to inventory involves selecting the product type and entering relevant information. The system validates all inputs to ensure data integrity, checking for positive prices, valid quantities, and appropriate attribute values. Products are immediately available for order processing upon addition.

**B. Order Creation and Processing**

Order processing begins with creating a new order by entering a customer name. The system validates that the name is not empty and creates an Order object to hold the customer's selections. Staff can then add items to the order by selecting from available inventory, specifying quantities, and confirming additions.

The system performs real-time validation during order processing, checking stock availability before allowing items to be added. When an item is added to an order, the inventory quantity is automatically reduced to reflect the reservation. Orders can contain multiple items of different types, demonstrating the polymorphic nature of the system.

**C. Discount Calculation System**

Each product type implements its own discount calculation logic through method overriding. Cakes receive discounts based on the number of layers and custom design status (5-20%). Pastries get discounts according to their type (croissant, danish, tart, eclair) with additional discounts for filled varieties (8-18%). Breads have discounts determined by grain type and loaf size (5-17%).

The discount system demonstrates polymorphism in action—the same getDiscount() method call produces different results based on the actual object type and its attributes. Final prices are calculated automatically by applying these discounts to base prices.

**D. Search and Statistics**

The search functionality allows users to find products by partial name matching, making it easy to locate specific items in large inventories. The system performs case-insensitive searches and displays all matching products with complete details.

Statistical reporting provides business intelligence through calculated metrics including total inventory value, product counts by category, total quantities, and identification of the most expensive product. These statistics help managers make informed decisions about inventory management and pricing strategies.

### User Interaction Flow

1. **System Startup:** User launches the application and sees the welcome screen with the main menu
2. **Menu Navigation:** User selects options using numeric input (1-9)
3. **Inventory Operations:** User can view, add, or search products as needed
4. **Order Creation:** User creates a new order by entering customer name
5. **Item Selection:** User adds items to the order by selecting from inventory and specifying quantities
6. **Order Review:** User views the complete order with all details and calculated totals
7. **Order Completion:** User confirms and completes the order, updating inventory
8. **Statistics Review:** User can view inventory statistics at any time
9. **System Exit:** User selects exit option to terminate the program

### Input and Output Specifications

**Inputs:**
- Menu selections (integers 1-9)
- Product information (strings for names, types, flavors; doubles for prices; integers for quantities)
- Customer names (strings)
- Order quantities (integers)
- Confirmation responses (yes/no strings)
- Search terms (strings)

**Outputs:**
- Formatted menu displays with box-drawing characters
- Detailed product information with all attributes
- Order summaries with itemized lists and totals
- Inventory statistics with calculated metrics
- Success/error messages for user actions
- Stock availability notifications
- Discount information and final prices

### Program Flow

The program follows a main loop structure that continuously displays the menu and processes user selections until the exit option is chosen. Each menu option triggers specific functionality through method calls, maintaining clear separation of concerns. The system validates all inputs before processing, provides immediate feedback for user actions, and maintains data consistency throughout operation.

---

## 4. TECHNICAL IMPLEMENTATION

### Selection Structures Implementation

The system extensively uses selection structures to control program flow and validate data:

**1. If-Else Statements (Multiple Locations):**
- **Input Validation:** Product.java uses if-else in setter methods (setName, setPrice, setQuantity) to validate that names are not empty, prices are positive, and quantities are non-negative
- **Stock Checking:** The isInStock() method in Product.java uses if-else to return true/false based on quantity
- **Order Validation:** BakerySystem.java uses if-else to check if orders exist before allowing operations
- **Quantity Validation:** addItemToOrder() method uses if-else-if chains to validate product selection and quantity availability

**2. Switch Statements (Multiple Locations):**
- **Menu Navigation:** BakerySystem.java main() method uses a switch statement with 9 cases to handle menu selections
- **Product Type Selection:** addProductToInventory() uses switch to create different product types based on user choice
- **Discount Calculation:** Each child class (Cake, Pastry, Bread) uses switch statements in getDiscount() methods to calculate type-specific discounts
- **Category Counting:** Order.java uses switch in displayCategorySummary() to count products by category

**3. Complex Conditional Logic:**
- **Cake.isSuitableForEvents():** Uses compound conditions with logical AND operators to check multiple criteria
- **Bread.isHealthyOption():** Combines multiple conditions with OR and AND operators
- **Input validation loops:** Use conditions to check for valid numeric input and positive values

### Loop Structures Implementation

The system implements all three types of loops as required:

**1. For Loops (Most Common):**
- **Inventory Display:** viewInventory() in BakerySystem.java iterates through inventory array to display all products
- **Order Display:** displayOrder() in Order.java iterates through order items
- **Statistics Calculation:** displayStatistics() uses for loop to calculate totals and counts
- **Product Search:** searchProduct() uses for loop to find matching products
- **Total Calculation:** calculateTotal() and calculateTotalDiscount() in Order.java use for loops

**2. While Loops (Input Validation):**
- **Integer Input Validation:** getIntInput() method uses while loop to repeatedly prompt until valid integer is entered
- **Double Input Validation:** getDoubleInput() method uses while loop with try-catch for validation
- **Customer Name Validation:** createNewOrder() uses while loop to ensure non-empty customer name

**3. Do-While Loop (Main Program Loop):**
- **Main Menu Loop:** The main() method in BakerySystem.java uses a do-while loop to ensure the menu displays at least once and continues until user selects exit option

### Classes and Methods Structure

**Class Hierarchy:**

1. **Product (Parent Class):**
   - **Attributes:** name, price, quantity, category (all private - encapsulation)
   - **Constructors:** Parameterized and default constructors
   - **Methods:** Getters/setters with validation, calculateTotalValue(), isInStock(), reduceQuantity(), addQuantity(), displayInfo(), getDiscount(), getFinalPrice()
   - **Purpose:** Base class providing common functionality for all products

2. **Cake (Child Class extends Product):**
   - **Additional Attributes:** flavor, layers, hasCustomDesign
   - **Constructor:** Uses super() to call parent constructor
   - **Overridden Methods:** displayInfo(), getDiscount()
   - **Unique Methods:** calculatePrepTime(), isSuitableForEvents()

3. **Pastry (Child Class extends Product):**
   - **Additional Attributes:** type, isFilled, fillingType
   - **Constructor:** Uses super() to call parent constructor
   - **Overridden Methods:** displayInfo(), getDiscount()
   - **Unique Methods:** estimateCalories(), isBreakfastItem()

4. **Bread (Child Class extends Product):**
   - **Additional Attributes:** grainType, isSliced, loafSize
   - **Constructor:** Uses super() to call parent constructor
   - **Overridden Methods:** displayInfo(), getDiscount()
   - **Unique Methods:** getShelfLifeDays(), isHealthyOption(), getPricePer100g()

5. **Order (Helper Class):**
   - **Attributes:** customerName, items array (Product[]), itemCount
   - **Methods:** addItem(), displayOrder(), calculateTotal(), calculateTotalDiscount(), displaySummary(), displayCategorySummary(), findMostExpensiveItem()
   - **Purpose:** Manages customer orders and demonstrates polymorphism

6. **BakerySystem (Main Class):**
   - **Static Attributes:** scanner, inventory array, inventoryCount, currentOrder
   - **Methods:** main(), displayMainMenu(), initializeInventory(), viewInventory(), addProductToInventory(), createNewOrder(), addItemToOrder(), viewCurrentOrder(), completeOrder(), searchProduct(), displayStatistics(), getIntInput(), getDoubleInput()
   - **Purpose:** Main application controller and user interface

**Encapsulation:** All classes use private attributes with public getter/setter methods, demonstrating proper encapsulation principles.

### Inheritance and Polymorphism Implementation

**Inheritance Hierarchy:**

The system implements a clear parent-child inheritance structure:
- **Product** (parent) ← **Cake** (child)
- **Product** (parent) ← **Pastry** (child)
- **Product** (parent) ← **Bread** (child)

**Use of Super Keyword:**
- All child class constructors call super() to initialize parent class attributes
- Overridden displayInfo() methods call super.displayInfo() to display common information before adding specific details

**Method Overriding (Polymorphism):**

1. **displayInfo() Method:**
   - Defined in Product parent class with basic implementation
   - Overridden in Cake, Pastry, and Bread to add type-specific information
   - Each override calls super.displayInfo() first, then adds unique details

2. **getDiscount() Method:**
   - Defined in Product parent class returning 0.0 (no discount)
   - Overridden in Cake with switch statement based on layers and custom design
   - Overridden in Pastry with switch statement based on type and filling
   - Overridden in Bread with switch statement based on grain type and size

**Polymorphic Behavior Examples:**

1. **Polymorphic Array Storage:**
   - `Product[] inventory` in BakerySystem.java stores Cake, Pastry, and Bread objects
   - `Product[] items` in Order.java stores different product types in same array

2. **Polymorphic Method Calls:**
   - `inventory[i].displayInfo()` calls the appropriate version based on actual object type
   - `items[i].getDiscount()` returns different discount values based on object type
   - `items[i].getFinalPrice()` uses polymorphic getDiscount() to calculate final price

3. **Runtime Polymorphism:**
   - When iterating through inventory or order items, the correct overridden method is called at runtime based on the actual object type, not the reference type
   - This demonstrates true polymorphism—same method call producing different behavior

**instanceof Operator:**
- Used in addItemToOrder() to determine actual object type when creating order copies
- Demonstrates type checking in polymorphic contexts

### Key Algorithms and Logic

1. **Discount Calculation Algorithm:**
   - Base discount determined by product type and attributes using switch statements
   - Additional discounts added based on secondary characteristics (filling, size, design)
   - Final price calculated as: price - (price × discount)

2. **Inventory Management Algorithm:**
   - When item added to order: validate quantity → create copy → add to order → reduce inventory
   - Ensures inventory consistency and prevents overselling

3. **Search Algorithm:**
   - Linear search through inventory array
   - Case-insensitive partial string matching using toLowerCase() and contains()
   - Counts and displays all matches

4. **Statistics Calculation:**
   - Single pass through inventory array
   - Accumulates totals, counts categories, finds maximum price
   - Efficient O(n) time complexity

5. **Input Validation Algorithm:**
   - Try-catch blocks for numeric parsing
   - While loops continue until valid input received
   - Additional range checking for business logic validation

---

## CONCLUSION

The Bakery Order Management System successfully demonstrates all required Java programming concepts including selection structures (if-else, switch), loops (for, while, do-while), object-oriented design with classes and methods, inheritance hierarchy, and polymorphism through method overriding. The system provides practical functionality for bakery operations while serving as an educational example of professional software development practices. The clean code structure, comprehensive comments, and user-friendly interface make it suitable for both practical use and academic study.

---

**End of Abstract**
