<div align="center">
  <h1>Selenium UI Automation</h1>
  <p><strong>Enterprise End-to-End QA Framework · DEPI · AMIT Learning</strong></p>
  <p>Sprint 4 · Java · TestNG · Page Object Model</p>
  <a href="../README.md">Back to project overview</a>
</div>

---

![Java](https://img.shields.io/badge/Java-17-ED8B00?style=flat-square&logo=openjdk&logoColor=white)
![Selenium](https://img.shields.io/badge/Selenium-4.53.0-43B02A?style=flat-square&logo=selenium&logoColor=white)
![TestNG](https://img.shields.io/badge/TestNG-7.12.0-334155?style=flat-square)
![Maven](https://img.shields.io/badge/Maven-Build-C71A36?style=flat-square&logo=apachemaven&logoColor=white)

## Overview

A reusable black-box UI automation framework for the [BrowserStack Demo Store](https://bstackdemo.com/). Java and Selenium WebDriver handle browser interaction; TestNG organizes tests and assertions; Maven manages dependencies and execution.

## Architecture

```mermaid
flowchart TD
    A["Maven / TestNG suite"] --> B["Four test classes"]
    B --> C["Seven Page Objects"]
    B --> D["DriverManager"]
    C --> E["WaitHelper"]
    C --> F["Selenium WebDriver"]
    E --> F
    D --> F
    F --> G["Firefox / BrowserStack Demo Store"]
```

| Component | Responsibility |
| --- | --- |
| [HomePage](src/main/java/Pages/HomePage.java) | Catalog, filtering, sorting and navigation |
| [LoginPage](src/main/java/Pages/LoginPage.java) | Sign-in interactions |
| [CartDrawer](src/main/java/Pages/CartDrawer.java) | Cart operations, quantity and subtotal |
| [CheckoutPage](src/main/java/Pages/CheckoutPage.java) | Shipping details and order submission |
| [ConfirmationPage](src/main/java/Pages/ConfirmationPage.java) | Confirmation and receipt flow |
| [FavouritesPage](src/main/java/Pages/FavouritesPage.java) | Wishlist interactions |
| [OrdersPage](src/main/java/Pages/OrdersPage.java) | Order history |
| [WaitHelper](src/main/java/Pages/WaitHelper.java) | Custom visibility polling at 500 ms intervals |
| [DriverManager](src/test/java/base/DriverManager.java) | Browser setup, per-method cookie cleanup and browser shutdown |

## Active source coverage

| Test class | Active methods | Scope |
| --- | ---: | --- |
| [Authentication](src/test/java/Authentication/Authentication.java) | 15 | Sign-in and sessions |
| [ProductCatalog](src/test/java/Product_Catalog/ProductCatalog.java) | 14 | Catalog, vendor filtering and sorting |
| [Cart_Wishlist](src/test/java/Cart_and_Wishlist/Cart_Wishlist.java) | 14 | Cart and wishlist operations |
| [Checkout](src/test/java/Checkout/Checkout.java) | 14 | Shipping, checkout and order history |
| **Total** | **57** | |

## Recorded execution results

| Xray execution | Recorded runs | Passed | Failed | Pass rate |
| --- | ---: | ---: | ---: | ---: |
| `BSTACK-162` | 56 | 56 | 0 | 100% |

> The source contains 57 active TestNG methods; the historical Xray execution records 56 runs. These are distinct counts, not proof that all 57 methods passed in that execution.

## Configuration

- [pom.xml](pom.xml): Java 17, Selenium 4.53.0, TestNG 7.12.0, Maven Surefire 3.2.5.
- [testng.xml](testng.xml): suite configuration for all four test classes.
- [ProductCatalog.feature](src/test/resources/features/catalog/ProductCatalog.feature): Gherkin specification. Cucumber dependencies are present, but there is no complete executable Cucumber runner and step-definition implementation in the provided source.

## How to run

Prerequisites: JDK 17, Maven, Firefox and internet access for dependencies and the demo site.

From the repository root:

```bash
cd Automation
mvn clean test
```

Alternatively, open the Automation Maven project in IntelliJ IDEA, load dependencies and run `testng.xml` or an individual TestNG method.

TestNG lifecycle: `@BeforeClass` initializes Firefox; `@BeforeMethod` deletes cookies and reloads the home page; `@AfterClass` quits the driver. Maven Surefire output is generated under `target/surefire-reports/`.

## Execution boundaries

- Automated execution currently targets Firefox; manual cross-browser testing is documented separately.
- Tests interact with the external demo application, not its internal source or database.
- Timing and external availability can influence fresh executions. Recorded results are available in the [Xray report](../Jira/Xray_Reports/Test%20Executions%20Report.csv).
