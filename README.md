![Java](https://img.shields.io/badge/Language-Java-orange?style=for-the-badge&logo=java)
![OOP](https://img.shields.io/badge/OOP-Concepts-blue?style=for-the-badge)
![Abstraction](https://img.shields.io/badge/Abstraction-✔-success?style=for-the-badge)
![Inheritance](https://img.shields.io/badge/Inheritance-✔-brightgreen?style=for-the-badge)
![Polymorphism](https://img.shields.io/badge/Polymorphism-✔-blueviolet?style=for-the-badge)
![Interface](https://img.shields.io/badge/Interfaces-✔-yellow?style=for-the-badge)
![Status](https://img.shields.io/badge/Status-Completed-success?style=for-the-badge)

# 🚗 Vehicle Tracking System

A simple **Java Object-Oriented Programming (OOP)** project that demonstrates the core principles of OOP through a Vehicle Tracking System. The project includes different vehicle types, location tracking functionality, and showcases abstraction, inheritance, interfaces, and polymorphism.

---

## 📚 Project Overview

This project was developed as part of my Object-Oriented Programming (OOP) learning. It models a basic vehicle tracking system where different vehicle types inherit from a common abstract class and implement a tracking interface.

---

## ✨ Features

- Create different vehicle types
- Display vehicle details
- Update vehicle location
- Set vehicle location
- Get vehicle location
- Demonstrates runtime polymorphism
- Uses abstract classes and interfaces

---

## 🛠 Technologies Used

- Java
- Object-Oriented Programming (OOP)

---

## 📂 Project Structure

```
Vehicle-Tracking-System-Java/
│
├── Main.java
└── README.md
```

---

## 🧩 OOP Concepts Demonstrated

### ✅ Abstraction
- `Vehicle` is an abstract class containing common attributes and abstract methods.

### ✅ Inheritance
- `Car` and `Truck` inherit from the `Vehicle` class.

### ✅ Interface
- `Trackable` defines methods for setting and getting a vehicle's location.

### ✅ Polymorphism
- Objects of `Car` and `Truck` are referenced using the `Vehicle` type.

### ✅ Method Overriding
- Each subclass provides its own implementation of the abstract and interface methods.

---

## 📋 Class Diagram

```
              Vehicle (Abstract)
            ----------------------
            registrationNumber
            model
            ----------------------
            displayDetails()
            updateLocation()
                    ▲
          ┌─────────┴─────────┐
          │                   │
        Car                Truck
          │                   │
          └─────────┬─────────┘
                    │
              Trackable Interface
          -------------------------
          setLocation()
          getLocation()
```

---

## ▶️ Sample Output

```
Car Model: Toyota, Registration Number: 12345
Setting car location
Getting car location

Truck Model: Mercedes, Registration Number: 67890
Setting truck location
Getting truck location
```

---

## 🎯 Learning Outcomes

Through this project I learned:

- Abstract Classes
- Interfaces
- Inheritance
- Polymorphism
- Method Overriding
- Object Casting
- Java Class Design

---

## 🚀 Future Improvements

- Store vehicle location using coordinates
- Add GPS simulation
- Multiple vehicle management
- File handling
- Database integration
- GUI using JavaFX or Swing

---

## 🎓 Academic Information

**Course:** Object-Oriented Programming (OOP)

**Language:** Java

---

## 👨‍💻 Author

**Huzaifa Abdul Rahman**

BS Artificial Intelligence Student

Air University
