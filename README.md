# Bridge Pattern Implementation - Shapes & Renderers

A clean Java implementation of the Bridge design pattern demonstrating the separation of shapes (abstraction) from their rendering methods (implementation).

## Overview

This project implements the **Bridge Pattern** to decouple shape abstractions (Circle, Square) from their rendering implementations (Vector, Raster). This allows shapes and renderers to evolve independently and enables runtime flexibility.

##  Project Structure
![img.png](img.png)

## Design Pattern Benefits

- **Decoupling**: Shapes and renderers can vary independently
- **Extensibility**: Easy to add new shapes or renderers
- **Runtime Flexibility**: Change renderers at object creation
- **Single Responsibility**: Each class has one reason to change

## Quick Start

### Prerequisites
- Java 11 or higher
- No external dependencies required

### Compilation & Execution
CLI Features
The interactive command-line interface offers:

Predefined Shapes Demo - See working examples

Create Custom Shape - Interactive shape creation

All Combinations - Display all shape-renderer combinations

Exit - Close the application

Clean Code Principles Applied
- Principle - Implementation
- Meaningful Names -	VectorRenderer, RasterRenderer, descriptive method names
- Single Responsibility - Each class has one clear purpose
- Open/Closed - Easy to extend without modifying existing code
- Composition over Inheritance - Shapes compose renderers instead of inheriting behavior
- Small Methods - Methods are concise and focused
- Immutable State - final fields prevent state modification
- Defensive Programming - Proper validation and null checks