# Product Inventory & Shop Application

A Java console application that simulates a basic shop system with inventory management and a shopping cart. Built using object-oriented principles including inheritance and polymorphism. Developed as a college project at Technological University Dublin.

---

## What it does

The app runs in the terminal and has two main menus:

### Product Menu (Sales / Customer side)
- Browse the inventory
- Add items to a shopping cart
- Remove items from the cart
- Edit item quantity in the cart
- View current cart and running total
- Checkout — enter payment, calculates change if overpaid

### Sales Menu (Admin / Staff side)
- Add new products (Electronics or Clothing)
- Edit a product's name or price
- Find a product by ID
- Remove a product from inventory
- Print all products, or filter by Electronics or Clothing only

---

## Pricing & IDs

Products are auto-assigned IDs from two central counters:
- Clothing IDs start at **103** and increment
- Electronics IDs start at **203** and increment

The app pre-populates with four sample products on startup:

| ID | Name | Type | Price |
|----|------|------|-------|
| 101 | T-Shirt | Clothing | €19.99 |
| 102 | Jeans | Clothing | €49.99 |
| 201 | Headphones | Electronics | €39.99 |
| 202 | Smartphone | Electronics | €299.99 |

---

## Project structure

```
src/
├── Application.java     # Main class — all menus and logic
├── Product.java         # Base class (ID, name, price, quantity)
├── Clothing.java        # Extends Product — adds size and colour
└── Electronics.java     # Extends Product — adds brand and model
```

---

## How to run

### Requirements
- Java 8 or higher
- Any IDE (IntelliJ, NetBeans, Eclipse) or just a terminal

### Steps

**In an IDE:**
1. Open the project
2. Run `Application.java` as the main class

**In a terminal:**
```bash
javac *.java
java Application
```

---

## Built with

- Java
- Object-oriented design (inheritance, polymorphism)
- Java Collections (ArrayList)
- Console I/O (Scanner, BufferedReader)

---

## Author

Seanne Oriemo  
BSc Data Science and Artificial Intelligence, TU Dublin  
[LinkedIn](https://www.linkedin.com/in/seanne-oriemo-8937b5299/) | [GitHub](https://github.com/SeanneDSAI)
