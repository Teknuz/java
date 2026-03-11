
# ♻️ Eco-Points & 💈 Barber Points Tracker (Java OOP Project)

This project demonstrates **Object-Oriented Programming (OOP) concepts in Java** through the development of a simple console-based management system.

The repository contains **two versions of the same logical system**:

1. **Eco-Points Recycling Tracker** – tracks recycling activity for households.
2. **Barber Points Services Tracker** – an adapted version that tracks services in a barber shop and rewards loyalty points.

The second system was built by **refactoring and adapting the first system's architecture**, demonstrating how the same programming logic can be reused for different domains.

---

# 📚 Project Purpose

This project was developed as a **learning exercise to practice core Java programming concepts**, including:

* Object-Oriented Programming (OOP)
* Classes and objects
* Encapsulation
* Lists and collections
* HashMaps
* File persistence using serialization
* Exception handling
* Console-based user interaction
* Basic reporting and data aggregation

---

# ♻️ System 1: Eco-Points Recycling Tracker

The **Eco-Points Recycling Tracker** allows households to log recycling events and earn eco-points based on the amount of recycled materials.

## Features

* Register households
* Log recycling events
* Track recycling materials and weight
* Calculate eco-points
* Display recycling history
* Generate community reports
* Save and load data from file

## Example Workflow

```
1. Register Household
2. Log Recycling Event
3. Display Households
4. Display Household Recycling Events
5. Generate Reports
6. Save and Exit
```

### Example Event

```
Material: Plastic
Weight: 2.5 kg
Eco Points Earned: 25
```

### Reports

The system can calculate:

* Household with highest eco-points
* Total community recycling weight

---

# 💈 System 2: Barber Points Services Tracker

The **Barber Points Services Tracker** is a **refactored version of the recycling system** adapted to simulate a loyalty system for a barber shop.

Instead of recycling materials, the system tracks **barber services performed for clients**.

Clients earn **barber points** for each service they receive.

---

## Features

* Register clients
* Log barber services
* Track service history
* Calculate loyalty points
* Generate reports
* Save and load client data

---

## Services Available

| Service  | Points |
| -------- | ------ |
| Haircut  | 10     |
| Beard    | 7      |
| Eyebrows | 5      |

---

## Example Workflow

```
1. Register Client
2. Log Service Event
3. Display Clients
4. Display Client Service History
5. Generate Reports
6. Save and Exit
```

---

## Example Service Event

```
Service: Haircut
Quantity: 2
Points Earned: 20
```

---

# 🧠 Key Programming Concepts Used

## Object-Oriented Programming

The project uses multiple classes to represent system entities.

```
Cliente
ServiceEvents
BarberPointsServicesTracker
```

Each class encapsulates data and behaviors related to that entity.

---

## Collections

### HashMap

Used to store and retrieve clients efficiently.

```
Map<String, Cliente>
```

### ArrayList

Used to store service events per client.

```
List<ServiceEvents>
```

---

## File Persistence

Data is saved using **Java serialization**.

```
ObjectOutputStream
ObjectInputStream
```

This allows the system to persist client data between executions.

---

## Exception Handling

User inputs are validated using `try-catch` blocks to prevent runtime errors.

Example:

```
try {
    Integer.parseInt(input);
} catch (NumberFormatException e) {
    System.out.println("Invalid input");
}
```

---

# 🏗️ Project Structure

```
project/
│
├── BarberPointsServicesTracker.java
├── Cliente.java
├── ServiceEvents.java
│
├── clients.ser
│
└── README.md
```

---

# ⚙️ How to Compile

Make sure you have **Java installed**.

Compile all classes:

```bash
javac BarberPointsServicesTracker.java Cliente.java ServiceEvents.java
```

---

# ▶️ How to Run

```bash
java BarberPointsServicesTracker
```

---

# 💾 Data Storage

The system automatically saves client data to:

```
clients.ser
```

If the file does not exist, the system starts with empty data.

---

# 🧩 Example Client Data

```
Client ID: C001
Name: Juan
Address: Asunción
Join Date: 2026-03-10
Total Services: 4
Total Points: 32
```

---

# 🔄 Refactoring Demonstration

One of the key goals of this project was to show how **software architecture can be reused across domains**.

| Recycling System | Barber System    |
| ---------------- | ---------------- |
| Household        | Cliente          |
| RecyclingEvent   | ServiceEvents    |
| Material Type    | Service Name     |
| Weight           | Service Quantity |
| Eco Points       | Barber Points    |

This demonstrates how **core logic can be adapted without rewriting the entire system**.

---

# 🚀 Possible Improvements

Future enhancements could include:

* Adding more services
* Loyalty rewards system
* Client search by name
* Service pricing and revenue tracking
* Sorting clients by points
* Using enums for service types
* Storing data in JSON or databases
* Creating a graphical interface (GUI)
* Building a REST API

---

# 🎯 Learning Outcome

Through this project I practiced:

* Refactoring existing code
* Designing object-oriented systems
* Implementing collections and data structures
* Handling user input safely
* Persisting application data
* Generating reports from aggregated data

---

# 👨‍💻 Author

José Gómez

Engineering Informatics Student
Passionate about software development, backend systems, and automation.
