# BankingSystem-Service-DAO

A simple Java-based Banking System project implemented using **Service** and **DAO** layers to demonstrate clean layered architecture and core banking operations.

---

##  Project Overview

This project simulates basic banking functionalities such as:
- Checking account balance
- Transferring money between accounts
- Validating account details
- Handling insufficient balance scenarios

The main goal of this project is to demonstrate **separation of concerns** using **Service** and **DAO** design patterns.

---

##  Architecture Used

The project follows a **Layered Architecture**:

### 1️.Service Layer
- Contains business logic
- Performs validations
- Handles exceptions
- Communicates with DAO layer

### 2️. DAO Layer
- Handles database-related operations
- Performs CRUD operations
- Abstracts database access from service logic

---

---

##  Functionalities

- ✔ Validate account number
- ✔ Check account balance
- ✔ Transfer money between two accounts
- ✔ Handle insufficient funds using custom exception
- ✔ Maintain transaction consistency

---

##  Technologies Used

- Java
- JDBC (for database interaction)
- MySQL / Any RDBMS
- Exception Handling
- DAO Design Pattern

---

##  Key Concepts Demonstrated

- Service & DAO Layer separation
- Exception handling using custom exceptions
- Clean code and modular design
- Reusable and maintainable architecture

---

##  Sample Operations

- `checkBalance(accountNumber)`
- `transfer(TransferBean transferBean)`

---

##  How to Run

1. Clone the repository  
2. Import the project into Eclipse / IntelliJ  
3. Configure database connection in DAO  
4. Run service methods to test functionalities  

---

## Future Enhancements

- Add user authentication
- Transaction history
- REST API integration
- Logging and auditing
- Unit testing with JUnit

---
## Output
<img width="857" height="308" alt="image" src="https://github.com/user-attachments/assets/ab713adf-72bc-4da6-ac78-234a069b3e2c" />


##  Author

**Navaneetha C**
