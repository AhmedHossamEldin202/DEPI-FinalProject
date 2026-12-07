# Automated UI Testing Framework — BrowserStack Demo Store

![Java](https://img.shields.io/badge/Java-17%2B-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Selenium](https://img.shields.io/badge/Selenium_WebDriver-4.x-43B02A?style=for-the-badge&logo=selenium&logoColor=white)
![TestNG](https://img.shields.io/badge/TestNG-7.x-FF7F00?style=for-the-badge&logo=testng&logoColor=white)
![POM](https://img.shields.io/badge/Design_Pattern-Page_Object_Model-0052CC?style=for-the-badge)

## Overview
This directory contains the **Automated UI Regression Suite** for the [BrowserStack Demo Store](https://bstackdemo.com/), developed in **Sprint 4** of the **Digital Egypt Pioneers Initiative (DEPI)** Graduation Project using **Java**, **Selenium WebDriver**, **TestNG**, and the **Page Object Model (POM)** design pattern.

---

## Framework Architecture

* **Page Object Classes (`src/main/java/Pages/`):**
  * `HomePage.java` — Catalog grid, vendor checkboxes, sorting dropdown, and navigation header
  * `LoginPage.java` — Sign-in modal dropdowns and authentication actions
  * `CartDrawer.java` — Slide-in cart drawer, quantity controls, subtotal, and item removal
  * `CheckoutPage.java` — Shipping address inputs and order submission
  * `ConfirmationPage.java` — Order confirmation message, receipt download, and continue shopping
  * `FavouritesPage.java` — Wishlist product cards and heart toggles
  * `OrdersPage.java` — User order history verification
  * `WaitHelper.java` — Explicit wait synchronization utilities
* **Base Driver Setup (`src/test/java/base/`):**
  * `DriverManager.java` — WebDriver lifecycle management, browser initialization, and clean session setup per test method.
* **BDD Feature Specifications (`src/test/resources/features/`):**
  * `ProductCatalog.feature` — Gherkin BDD scenarios documenting catalog filtering and sorting rules.

---

## Automated Test Coverage (57 Automated Methods)

| Test Class | Module | Automated Methods | Key Scenarios Covered |
| :--- | :--- | :---: | :--- |
| `Authentication.java` | User Authentication & Sessions | 15 | Valid personas, locked user, blank/invalid credentials, logout cart reset |
| `ProductCatalog.java` | Product Catalog, Filters & Sorting | 14 | Default 25 items, single/multi-vendor OR filter, ascending/descending price sort |
| `Cart_Wishlist.java` | Shopping Cart & Wishlist | 14 | Add/remove items, quantity `+`/`-`, subtotal & installments, wishlist persistence |
| `Checkout.java` | Checkout Flow & Order History | 14 | Empty cart guard, shipping form validation, order confirmation, receipt & orders page |
| **Total** | — | **57** | **100% Execution Pass Rate (`BSTACK-162`)** |

---

## How to Run the Suite

### Option 1: Using Maven CLI
```bash
cd Automation
mvn clean test
