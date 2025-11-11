# Bakery Order Management System

## 📋 Project Overview

A comprehensive Java-based console application for managing bakery operations including inventory management and order processing. This system demonstrates advanced object-oriented programming concepts including inheritance, polymorphism, selection structures, and loops.

## 🎯 Features

- **Inventory Management**: Add, view, and search bakery products
- **Order Processing**: Create and manage customer orders
- **Product Categories**: Cakes, Pastries, and Breads with unique attributes
- **Automatic Discounts**: Product-specific discount calculations
- **Statistics**: Real-time inventory analytics and reporting
- **Input Validation**: Robust error handling and data validation

## 📁 Project Structure

```
BakerySystem/
├── Product.java          # Parent class for all products
├── Cake.java            # Child class for cake products
├── Pastry.java          # Child class for pastry products
├── Bread.java           # Child class for bread products
├── Order.java           # Order management class
├── BakerySystem.java    # Main application class
├── PROJECT_ABSTRACT.md  # Detailed project documentation
└── README.md            # This file
```

## 🔧 Technical Requirements

- **Java Development Kit (JDK)**: Version 8 or higher
- **Operating System**: Windows, macOS, or Linux
- **Memory**: Minimum 256 MB RAM
- **Disk Space**: 10 MB

## 📦 Compilation Instructions

### Method 1: Compile All Files at Once

```bash
javac -encoding UTF-8 Product.java Cake.java Pastry.java Bread.java Order.java BakerySystem.java
```

### Method 2: Compile Individual Files

```bash
javac -encoding UTF-8 Product.java
javac -encoding UTF-8 Cake.java
javac -encoding UTF-8 Pastry.java
javac -encoding UTF-8 Bread.java
javac -encoding UTF-8 Order.java
javac -encoding UTF-8 BakerySystem.java
```

**Note**: The `-encoding UTF-8` flag is required to properly handle special characters in the output formatting.

## 🚀 Running the Application

After successful compilation, run the application using:

```bash
java BakerySystem
```

## 📖 How to Use

### Main Menu Options

1. **View Inventory** - Display all products with details
2. **Add Product to Inventory** - Add new cakes, pastries, or breads
3. **Create New Order** - Start a new customer order
4. **Add Item to Current Order** - Add products to active order
5. **View Current Order** - Display order details and totals
6. **Complete Order** - Finalize and complete the order
7. **Search Product** - Find products by name
8. **Display Statistics** - View inventory analytics
9. **Exit** - Close the application

### Sample Workflow

1. **Start the application**: Run `java BakerySystem`
2. **View inventory**: Select option 1 to see available products
3. **Create an order**: Select option 3 and enter customer name
4. **Add items**: Select option 4, choose products and quantities
5. **Review order**: Select option 5 to see order summary
6. **Complete order**: Select option 6 to finalize

## 🎓 Programming Concepts Demonstrated

### 1. Selection Structures (10 points)
- **If-Else Statements**: Input validation, stock checking, order validation
- **Switch Statements**: Menu navigation, product type selection, discount calculation
- **Complex Conditions**: Multi-criteria validation with logical operators

### 2. Loops (10 points)
- **For Loops**: Inventory iteration, order display, statistics calculation
- **While Loops**: Input validation with error handling
- **Do-While Loop**: Main menu loop ensuring at least one execution

### 3. Functions, Methods, and Classes (15 points)
- **6 Classes**: Product, Cake, Pastry, Bread, Order, BakerySystem
- **Encapsulation**: Private attributes with public getter/setter methods
- **Constructors**: Parameterized and default constructors
- **Methods**: 50+ methods across all classes

### 4. Inheritance and Polymorphism (20 points)
- **Parent Class**: Product (base class)
- **Child Classes**: Cake, Pastry, Bread (inherit from Product)
- **Method Overriding**: displayInfo() and getDiscount() overridden in all child classes
- **Super Keyword**: Used in constructors and overridden methods
- **Polymorphic Arrays**: Product[] array holds different object types
- **Runtime Polymorphism**: Method calls resolved based on actual object type

## 📊 Class Hierarchy

```
Product (Parent)
├── Cake (Child)
│   ├── Attributes: flavor, layers, hasCustomDesign
│   └── Methods: calculatePrepTime(), isSuitableForEvents()
├── Pastry (Child)
│   ├── Attributes: type, isFilled, fillingType
│   └── Methods: estimateCalories(), isBreakfastItem()
└── Bread (Child)
    ├── Attributes: grainType, isSliced, loafSize
    └── Methods: getShelfLifeDays(), isHealthyOption()
```

## 💡 Sample Products (Pre-loaded)

### Cakes
- Chocolate Cake (2 layers, custom design) - $25.99
- Vanilla Cake (1 layer) - $22.99
- Red Velvet Cake (3 layers, custom design) - $28.99

### Pastries
- Croissant - $3.99
- Chocolate Danish (filled) - $4.99
- Fruit Tart (filled) - $5.99

### Breads
- White Bread (sliced, 500g) - $3.49
- Whole Wheat Bread (sliced, 600g) - $4.49
- Sourdough (800g) - $5.99

## 🎯 Discount System

Each product type has unique discount calculations:

- **Cakes**: 5-20% based on layers and custom design
- **Pastries**: 8-18% based on type and filling
- **Breads**: 5-17% based on grain type and size

## 🐛 Troubleshooting

### Compilation Errors

**Problem**: "unmappable character" errors
**Solution**: Use `-encoding UTF-8` flag when compiling

```bash
javac -encoding UTF-8 *.java
```

**Problem**: "javac: command not found"
**Solution**: Install JDK and ensure it's in your PATH

### Runtime Errors

**Problem**: "Could not find or load main class BakerySystem"
**Solution**: Ensure you're in the correct directory and .class files exist

```bash
ls *.class  # Verify class files exist
java BakerySystem  # Run from same directory as .class files
```

## 📝 Code Comments

All classes include comprehensive comments explaining:
- Class purpose and role in the system
- Implementation of required concepts (inheritance, polymorphism, loops, selection)
- Method functionality and parameters
- Complex logic and algorithms

## 📄 Documentation

See `PROJECT_ABSTRACT.md` for detailed documentation including:
- Project scope and objectives
- System functionality explanation
- Technical implementation details
- User interaction flow
- Input/output specifications

## 🎓 Academic Requirements Met

✅ Selection Structures (if, if-else, switch) - 10 points  
✅ Loops (for, while, do-while) - 10 points  
✅ Functions, Methods, Classes - 15 points  
✅ Inheritance and Polymorphism - 20 points  
✅ Code Comments - 5 points  
✅ 2-Page Abstract - 20 points  
✅ **Total: 80 points** (+ 20 points for presentation)

## 👨‍💻 Author Information

**Student Name**: [Your Name]  
**Student ID**: [Your Student ID]  
**Course**: [Your Course]  
**Date**: November 11, 2025

## 📞 Support

For questions or issues:
1. Review the PROJECT_ABSTRACT.md for detailed explanations
2. Check code comments for implementation details
3. Verify all compilation steps were followed correctly

## 🎉 Presentation Tips

1. **Introduction**: Explain the bakery management problem and solution
2. **Live Demo**: Run the application and demonstrate all features
3. **Code Walkthrough**: Show inheritance hierarchy and polymorphism examples
4. **Q&A**: Be ready to explain design decisions and concept implementations

---

**Good luck with your presentation! 🚀**
