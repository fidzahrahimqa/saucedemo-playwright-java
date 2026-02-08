# SauceDemo Playwright Automation (Java)

This repository contains a demo UI automation framework for the SauceDemo application using **Playwright with Java**.

The framework is designed with **Page Object Model (POM)** for better readability, maintainability, and scalability.

# Tech Stack

- Java 17+
- Playwright for Java
- Maven
- TestNG

# Project Structure

src
 ├─ test/java/base
 │   ├─ BaseTest.java
 │
 ├─ test/java/pages
 │   ├─ CartPage.java
 │   ├─ LoginPage.java
 │   ├─ ProductsPage.java
 │
 └─ test/java/tests/standarduser
 │   ├─ StandardUserTests.java
 ├─ test/java/utils
 │   ├─ AllureTestWatcher.java
 │   ├─ ScreenshotOnFailureExtension.java
 └─  ├─ TestData.java
 
 # Install Dependencies
 mvn clean install

 # Install Playwright browsers
 mvn exec:java -Dexec.mainClass=com.microsoft.playwright.CLI -Dexec.args="install"
 
 # Run Tests
 mvn test
 
 # Run Allure Reports
 mvn allure:serve


 
     
