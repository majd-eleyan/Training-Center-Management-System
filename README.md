# Training Center Management System (OOP Project)

A training center management system project using Java aims to apply and implement the fundamental concepts of OOP in a real-world system.

A console-based management application built in **Java** that implements advanced **Object-Oriented Programming (OOP)** concepts practically to manage training center operations (Students, Trainers, and Courses).

## 🚀 Applied OOP Concepts

This project directly demonstrates the implementation of the following core software design concepts:
* **Encapsulation:** Protecting class fields by making attributes `private` and accessing them through safe `getters` and `setters`.
* **Inheritance:** Creating a hierarchical structure where `Student` and `Trainer` inherit shared properties from an abstract base class `Person`.
* **Abstraction:** Utilizing an `abstract class` (`Person`) and an `Interface` (`Payable`) to standardise behaviours without enforcing specific implementations prematurely.
* **Polymorphism:** Demonstrating both dynamic binding (Method Overriding in `displayInfo()`) and static polymorphism (Method Overloading in `addStudent()`).
* **Aggregation (Has-A Relationship):** Designing the `Course` class to hold an independent instance of a `Trainer` object securely.
* **Deep Copying:** Implementing a proper Copy Constructor in the `Student` class to copy actual values rather than simple address references.
* **Exception Handling:** Encapsulating the main application menu loop in a `try-catch` block to handle `InputMismatchException` gracefully without crashing.

---
## 💻 Menu Structure

The system handles core data storage dynamically using `ArrayList` and interacts via a robust, persistent command-line menu containing:
1.  **Add Student:** Registers a student and auto-increments a `static studentCount` tracking variable.
2.  **Add Trainer:** Registers a trainer with distinct specialization and hourly rate configurations.
3.  **Add Course:** Adds a course and binds it smoothly to an existing trainer verified by their ID.
4.  **Display Operations:** Lists formatted information of all tracked elements.
5.  **Search Operations:** Efficiently filters records of entities matching a specified ID constraint.
6.  **Compare Two Students:** Employs an overridden `.equals()` method to evaluate logical equivalence of objects based on ID fields.
7.  **Calculate Salary:** Invokes interface abstractions to instantly evaluate financial summaries for trainers.
