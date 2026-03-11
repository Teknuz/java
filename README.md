# ♻️ Eco-Points, 💈 Barber Points & 🐶 PetCare Scheduler

### Java OOP Console Applications

![Java](https://img.shields.io/badge/Java-17%2B-orange)
![OOP](https://img.shields.io/badge/Concepts-OOP-blue)
![Collections](https://img.shields.io/badge/Java-Collections-green)
![File IO](https://img.shields.io/badge/FileIO-Serialization-yellow)
![Status](https://img.shields.io/badge/Project-Learning%20Portfolio-success)

This repository contains **multiple Java console applications designed to practice Object-Oriented Programming concepts and software design**.

The projects demonstrate how similar architectures can be reused across different domains such as:

* Recycling tracking
* Loyalty systems
* Pet appointment scheduling

---

# 📚 Learning Objectives

These projects were developed to practice key **Java programming skills**, including:

* Object-Oriented Programming (OOP)
* Classes and objects
* Encapsulation
* Inheritance and polymorphism
* Exception handling
* Collections framework
* File persistence
* Console-based user interaction
* Control structures (if, switch, loops)
* Input validation
* Report generation

---

# 🧩 Projects Included

| Project                           | Description                                    |
| --------------------------------- | ---------------------------------------------- |
| ♻️ Eco-Points Recycling Tracker   | Tracks recycling activity for households       |
| 💈 Barber Points Services Tracker | Loyalty points system for barber shop services |
| 🐶 PetCare Scheduler              | Appointment scheduling system for pets         |

---

# ♻️ Project 1 — Eco-Points Recycling Tracker

A console application that tracks **recycling activities for households**.

Users can log recycling events and earn eco-points based on the amount of recycled material.

---

## Features

✔ Register households
✔ Log recycling events
✔ Track recycled materials and weight
✔ Calculate eco-points
✔ Display recycling history
✔ Generate community reports
✔ Persist data using serialization

---

## Example Recycling Event

```text
Household: H001
Material: Plastic
Weight: 3 kg
Eco Points Earned: 30
```

---

# 💈 Project 2 — Barber Points Services Tracker

A **refactored version** of the recycling tracker adapted into a **barber shop loyalty system**.

Instead of recycling materials, the system tracks **barber services performed for clients** and awards loyalty points.

---

## Services

| Service  | Points |
| -------- | ------ |
| Haircut  | 10     |
| Beard    | 7      |
| Eyebrows | 5      |

---

## Example Service Event

```text
Client: C001
Service: Haircut
Quantity: 2
Points Earned: 20
```

---

## Example Reports

The system can generate:

* Client with the highest loyalty points
* Total services performed
* Total points accumulated
* Most requested service

---

# 🐶 Project 3 — PetCare Scheduler (Graded Assignment)

The **PetCare Scheduler** is a console-based appointment management system for pets.

This project was developed as a **graded assignment** to demonstrate mastery of core Java programming concepts.

---

## Assignment Evaluation

| Property      | Value             |
| ------------- | ----------------- |
| Type          | Graded assignment |
| Passing grade | 70%               |
| Attempts      | Unlimited         |
| Time limit    | None              |

---

# 🐾 System Overview

The system allows users to **register pets and schedule appointments** for veterinary care, grooming, or vaccinations.

---

# 🏗️ System Architecture

```mermaid
classDiagram

class Pet {
String petId
String name
String species
int age
String ownerName
String contactInfo
LocalDate registrationDate
List<Appointment> appointments
}

class Appointment {
String type
LocalDateTime dateTime
String notes
}

class PetCareScheduler {
Map<String, Pet> pets
registerPet()
scheduleAppointment()
displayRecords()
generateReports()
}

Pet "1" --> "*" Appointment
PetCareScheduler --> Pet
```

---

# 🐶 Pet Class

Each pet profile contains:

* Unique Pet ID
* Name
* Species or Breed
* Age
* Owner Name
* Contact Information
* Registration Date
* List of appointments

Appointments are stored using a **collection object**.

---

# 📅 Appointment Class

Each appointment includes:

* Appointment type

  * Vet visit
  * Vaccination
  * Grooming
* Date and time
* Optional notes

---

# ⚙️ Application Features

### Register Pet

Create a new pet profile including:

* Unique Pet ID
* Name
* Species/Breed
* Age
* Owner information
* Registration date

Duplicate IDs are handled and validated.

---

### Schedule Appointment

Users can schedule appointments for pets including:

* Appointment type
* Date and time
* Notes

Appointments are added to the pet's appointment list.

---

### Display Records

The system can display:

* All registered pets
* All appointments for a specific pet
* Upcoming appointments
* Past appointment history

---

### Generate Reports

Reports include:

* Pets with appointments in the next week
* Pets overdue for veterinary visits

Example:

```text
Pets overdue for vet visit:
- Bella
- Max
```

---

### Data Persistence

Pet and appointment data are stored using **Java File I/O**, ensuring data persists between program executions.

---

# 🧠 Java Concepts Demonstrated

These projects demonstrate multiple **Java programming fundamentals**.

---

## Object-Oriented Programming

Classes and objects represent system entities.

```java
Pet
Appointment
Cliente
ServiceEvents
```

---

## Collections Framework

Used for efficient data storage and retrieval.

| Collection | Usage                        |
| ---------- | ---------------------------- |
| ArrayList  | Store events or appointments |
| HashMap    | Store pets or clients        |
| HashSet    | Avoid duplicate values       |

---

## Control Structures

Used to control application logic.

Examples:

```java
if
switch
for
while
do-while
```

---

## Exception Handling

Applications use `try-catch-finally` blocks to handle invalid inputs and runtime errors.

Example:

```java
try {
 Integer.parseInt(input);
} catch (NumberFormatException e) {
 System.out.println("Invalid number");
}
```

---

# 📁 Project Structure

```text
java-console-projects/

│
├── recycling-tracker/
│   ├── EcoPointsRecyclingTracker.java
│   ├── Household.java
│   └── RecyclingEvent.java
│
├── barber-points-tracker/
│   ├── BarberPointsServicesTracker.java
│   ├── Cliente.java
│   └── ServiceEvents.java
│
├── petcare-scheduler/
│   ├── PetCareScheduler.java
│   ├── Pet.java
│   └── Appointment.java
│
└── README.md
```

---

# ⚙️ Compile

```bash
javac *.java
```

---

# ▶️ Run

```bash
java MainClassName
```

Example:

```bash
java PetCareScheduler
```

---

# 🚀 Future Improvements

Potential enhancements for these systems:

* Graphical interface (JavaFX)
* REST API backend
* Database integration
* User authentication
* Service pricing and revenue tracking
* Loyalty rewards system
* Automated reminders for appointments

---

# 🎓 Skills Demonstrated

Through these projects I practiced:

✔ Object-Oriented Programming
✔ System refactoring
✔ Input validation and exception handling
✔ Java collections framework
✔ File persistence
✔ Console application design
✔ Report generation logic

---

# 👨‍💻 Author

**José Gómez**

Engineering Informatics Student
Interested in:

* Backend development
* Software architecture
* Automation
* System design

---

⭐ If you found this project useful or interesting, feel free to fork or contribute.

---
# 📄 License