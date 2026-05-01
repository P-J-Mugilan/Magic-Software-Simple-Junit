# User Registration JUnit Demo

## Overview

This project demonstrates how to write unit tests in Java using JUnit with Apache Maven.

It is a simple **User Registration system** with validation logic and test cases.

---

## Technologies Used

* Java 21
* Maven
* JUnit 5

---

## Project Structure

```
user-registration-junit-demo/
│
├── README.md
├── pom.xml
├── src/
│   ├── main/java/com/example/
│   │     ├── model/User.java
│   │     ├── service/UserService.java
│   │     └── exception/InvalidUserException.java
│   │
│   └── test/java/com/example/
│         └── service/UserServiceTest.java
```

---

## Features

* User registration validation
* Custom exception handling
* Unit testing with multiple scenarios

---

## Validation Rules

* Username should not be empty
* Email must contain '@'
* Age must be 18 or above

---

## Test Cases Covered

* Valid user registration
* Empty username
* Invalid email format
* Age below 18

---

## How to Run the Project

### 1. Clone the repository

```bash
git clone https://github.com/your-username/user-registration-junit-demo.git
cd user-registration-junit-demo
```

### 2. Run tests using Maven

```bash\
mvn test
```

---

## Expected Output

* All tests should pass successfully
* If any validation fails, corresponding test will fail

---

## Learning Objectives

* Understand unit testing basics
* Learn how to use JUnit annotations
* Write test cases for real-world scenarios
* Handle exceptions in tests

---

##  Git Workflow Used

```bash
git init
git add .
git commit -m "Initial commit with JUnit testing project"
git branch -M main
git remote add origin https://github.com/your-username/user-registration-junit-demo.git
git push -u origin main
```

---

## Future Enhancements

* Add password validation
* Add database integration
* Use Spring Boot for REST API
* Introduce Mockito for mocking

---

## Author

* Mugilan

---

## Important Note

* Always write test cases for both **success and failure scenarios**
* Keep code clean and well-structured
* Use meaningful test method names
* Commit your code regularly using Git

---
