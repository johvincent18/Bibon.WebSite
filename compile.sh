#!/bin/bash

# Bakery System Compilation Script
# This script compiles all Java files for the Bakery Order Management System

echo "=========================================="
echo "  Bakery System - Compilation Script"
echo "=========================================="
echo ""

# Check if javac is available
if ! command -v javac &> /dev/null
then
    echo "ERROR: javac (Java compiler) not found!"
    echo "Please install JDK and ensure it's in your PATH"
    exit 1
fi

# Display Java version
echo "Java Compiler Version:"
javac -version
echo ""

# Compile all Java files
echo "Compiling Java files..."
echo ""

javac -encoding UTF-8 Product.java Cake.java Pastry.java Bread.java Order.java BakerySystem.java

# Check compilation status
if [ $? -eq 0 ]; then
    echo ""
    echo "✓ Compilation successful!"
    echo ""
    echo "Compiled files:"
    ls -lh *.class
    echo ""
    echo "=========================================="
    echo "  To run the application, use:"
    echo "  java BakerySystem"
    echo "=========================================="
else
    echo ""
    echo "✗ Compilation failed!"
    echo "Please check the error messages above"
    exit 1
fi
