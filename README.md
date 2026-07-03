# Bus Ticketing System
A modular Java application designed to handle bus bookings, user roles, ticket management, and payment processing. This project was developed as a unified management solution for public transportation or travel booking workflows.
## 📋 Table of Contents
 * Features
 * Project Structure
 * Getting Started
 * Technologies Used
## 🚀 Features
 * User Management: Separate modules to handle Admin, Person, and general User roles and authentication.
 * Booking System: Core architecture (BookingSystem) managing schedules, assignments, and availability.
 * Ticket Issuance: Dynamic ticket generation coupled with an IdGenerator for unique tracking.
 * Payment Processing: Integrated PaymentProcess mock workflow to simulate transaction validation.
 * Data Handling: A FileManager module to handle local data storage or system states.
## 📂 Project Structure
The project consists of the following tightly coupled Java classes:
 * Admin.java — Handles administrative controls and management privileges.
 * BookingSystem.java — Main system coordinator handling the logic of bookings.
 * Bus.java — Defines properties of transit vehicles (capacity, route, ID).
 * FileManager.java — Manages reading and writing necessary system files.
 * IdGenerator.java — Utility to auto-generate unique transaction and ticket IDs.
 * Main.java — The execution entry point of the application.
 * PaymentProcess.java — Validates and processes ticket transactions.
 * Person.java — Base class containing shared human/user attributes.
 * Tickets.java — Handles ticket models, pricing, and specific seat allocations.
 * User.java — Class defining consumer profiles and actions.
## 🛠️ Getting Started
### Prerequisites
 * Java Development Kit (JDK) 8 or higher installed on your machine.
### Installation & Execution
 1. Clone or download this repository.
 2. Compile all the files inside your terminal or favorite IDE (like VS Code, IntelliJ, or Eclipse):
 3. ## 💻 Technologies Used
 * Language: Java
 * Concepts: Object-Oriented Programming (OOP), File I/O, Modular System Design.
