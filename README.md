# CampusBoot – Mini Java Framework

### Java Reflection & Custom Annotations

## Project Overview

CampusBoot is a mini Java framework developed using Core Java to demonstrate how custom annotations and Java Reflection work behind frameworks like Spring Boot.

The project implements basic framework features such as an IoC Container, configuration value injection, field validation, and method-based URL routing without using any external libraries.

## Features

- **Custom Annotations:** `@Component`, `@Value`, `@Range`, and `@Route`
- **IoC Container:** Creates and manages objects using Java Reflection.
- **Value Injection:** Injects configuration values into fields.
- **Field Validation:** Validates integer fields using `@Range`.
- **URL Routing:** Maps request paths to methods using `@Route`.
- **404 Handling:** Displays a not-found message for unknown routes.

## Technologies Used

- Java 11+
- Java Reflection API
- Custom Annotations
- IntelliJ IDEA
- No External Libraries

## Project Structure

```text
CampusBoot/
│
├── Component.java
├── Value.java
├── Range.java
├── Route.java
│
├── Container.java
├── Validator.java
├── Router.java
│
├── GradeController.java
├── ReportPrinter.java
├── Student.java
├── Main.java
│
└── answers.txt
```

## How to Run

1. Clone or download this repository.
2. Open the project in IntelliJ IDEA.
3. Configure JDK 11 or later.
4. Open `Main.java`.
5. Click the Run button.
6. Check the output in the IntelliJ Console.

## Expected Output

<img width="1043" height="417" alt="OUTPUT" src="https://github.com/user-attachments/assets/88325404-026d-4036-bbba-f8295d3ee814" />


## Learning Objectives

- Understanding custom annotations.
- Learning Java Reflection.
- Implementing a basic IoC Container.
- Understanding configuration injection.
- Implementing runtime validation and method routing.

## Author

**Monira Akter Mahin**

- Student ID: IT24017
- Department: Information and Communication Technology
- Course: Software Engineering and Project Management

---

**Project:** CampusBoot  
**Language:** Java  
**Level:** Standard
