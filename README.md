# EcoMart — QA Automation Project (Selenium & Java)

A data-driven test automation framework built using **Selenium WebDriver**, **Java**, **TestNG**, and **Apache POI** to test the **EcoMart** e-commerce web application.

---

## About the Project

This project automates functional end-to-end testing for **EcoMart** (an online shopping web app) using the 
**Page Object Model (POM)** design pattern. Instead of hardcoding test inputs inside scripts, test data is read from 
external Excel sheets so new test scenarios can be added easily.

---

## Tools & Technologies Used

* **Language:** Java
* **Automation Tool:** Selenium WebDriver
* **Testing Framework:** TestNG (`testing.xml`)
* **Excel Data Handling:** Apache POI (`.xlsx`)
* **Build Tool:** Maven (`pom.xml`)
* **Design Pattern:** Page Object Model (POM)

---

## Folder Structure

```text
EcoMart-QA-Project/
├── src/test/java/
│   ├── Pages/                  # Web element locators and page actions
│   │   ├── BasePage.java
│   │   ├── Registration.java
│   │   ├── Login.java
│   │   ├── ProductListing.java
│   │   ├── ProductCard.java
│   │   └── CheckoutPage.java
│   ├── Scripts/                # TestNG test scripts
│   │   ├── BaseTest.java
│   │   ├── RegistrationTest.java
│   │   ├── LoginTest.java
│   │   ├── ProductListingTest.java
│   │   ├── ProductCardTest.java
│   │   └── CheckoutTest.java
│   └── Utils/                  # Helper classes
│       └── ExcelReader.java
├── Checkout_TestData.xlsx      # Input test data for checkout scenarios
├── EcoMart_Test_Case.xlsx      # Manual test cases and bug/execution tracking
├── pom.xml                     # Maven dependencies
└── testing.xml                 # TestNG suite configuration
