# 🛒 E-Commerce System (Java OOP Project)

## 📌 Overview

The **E-Commerce System** is a desktop-based Java application developed as a **3rd Semester Object-Oriented Programming (OOP) academic project**.

It simulates a real-world online shopping platform with **role-based access control**, allowing interaction between **Customer, Seller, and Admin**. The project focuses on applying clean software design using **core OOP principles**.

---

## 🎯 Objectives

* Apply Object-Oriented Programming concepts in a real system
* Design a modular and scalable desktop application
* Understand role-based system architecture
* Practice clean code and software structuring

---

## ✨ Features

### 👤 User Roles

* Customer Dashboard
* Seller Dashboard
* Admin Control Panel

### 🛍️ Core Functionalities

* Product browsing and catalog management
* Shopping cart system (add / remove / total calculation)
* Order placement and checkout flow
* Order history tracking
* Product approval and rejection (Admin)
* Inventory and stock management

---

## 🛠️ Tech Stack

* **Language:** Java (JDK 17+)
* **GUI:** Java Swing
* **Concepts:** OOP (Core Java)
* **Data Handling:** Java Collections Framework

---

## 🧠 OOP Concepts Demonstrated

### 🔒 Encapsulation

Data hiding using private fields with controlled access via getters/setters.

### 🧬 Inheritance

Specialized classes (e.g., SellerProduct) extend base Product functionality.

### 🔄 Polymorphism

Single interface used for multiple object behaviors at runtime.

### 📦 Abstraction

System broken into logical modules like User, Product, Order, and Dashboard.

---

## 🏗️ System Architecture

```
User (Abstract Concept)
│
├── Customer
├── Seller
└── Admin

Product System
│
├── Product
└── SellerProduct

Order System
│
├── Cart
└── Order Processing
```

---

## 🚀 Getting Started

### 📌 Requirements

* Java JDK 17 or higher
* VS Code / IntelliJ IDEA

---

### 💻 Run in VS Code / Cursor

```bash id="r1v8dk"
javac -d out src/Main.java
java -cp out Main
```

Steps:

1. Install Java Extension Pack
2. Open project folder
3. Run `Main.java`

---

### 🧑‍💻 Run in IntelliJ IDEA

1. Open project
2. Set Project SDK (JDK 17+)
3. Run `Main.java`

---

## 💡 Key Takeaway

This project helped strengthen my understanding of **real-world software design using OOP principles**, modular architecture, and Java desktop application development.

