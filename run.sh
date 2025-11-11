#!/bin/bash

# Bakery System Run Script
# This script runs the Bakery Order Management System

echo "=========================================="
echo "  Bakery Order Management System"
echo "=========================================="
echo ""

# Check if java is available
if ! command -v java &> /dev/null
then
    echo "ERROR: java not found!"
    echo "Please install JRE/JDK and ensure it's in your PATH"
    exit 1
fi

# Check if BakerySystem.class exists
if [ ! -f "BakerySystem.class" ]; then
    echo "ERROR: BakerySystem.class not found!"
    echo "Please compile the project first using:"
    echo "  ./compile.sh"
    echo "or"
    echo "  javac -encoding UTF-8 *.java"
    exit 1
fi

# Run the application
java BakerySystem
