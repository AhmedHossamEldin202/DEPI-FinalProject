# 🚀 Enterprise Automated Web & API Testing Framework
### Digital Egypt Pioneers Initiative (DEPI) — Graduation Project (QA Track)

[![Java](https://img.shields.io/badge/Java-17%2B-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)](https://www.oracle.com/java/)
[![Selenium](https://img.shields.io/badge/Selenium_WebDriver-4.x-43B02A?style=for-the-badge&logo=selenium&logoColor=white)](https://www.selenium.dev/)
[![TestNG](https://img.shields.io/badge/TestNG-7.x-FF7F00?style=for-the-badge&logo=testng&logoColor=white)](https://testng.org/)
[![Cucumber BDD](https://img.shields.io/badge/Cucumber_BDD-7.x-23D96C?style=for-the-badge&logo=cucumber&logoColor=white)](https://cucumber.io/)
[![Postman](https://img.shields.io/badge/Postman-Collections-FF6C37?style=for-the-badge&logo=postman&logoColor=white)](https://www.postman.com/)
[![Newman CLI](https://img.shields.io/badge/Newman-CLI_Runner-FF6C37?style=for-the-badge&logo=npm&logoColor=white)](https://www.npmjs.com/package/newman)
[![Jira & Xray](https://img.shields.io/badge/Jira_%26_Xray-Test_Management-0052CC?style=for-the-badge&logo=jira&logoColor=white)](https://www.atlassian.com/software/jira)
[![GitHub](https://img.shields.io/badge/GitHub-Repository-181717?style=for-the-badge&logo=github&logoColor=white)](https://github.com/AhmedHossamEldin202/DEPI-FinalProject)

An enterprise-grade Quality Assurance and Automation Testing ecosystem engineered for the **Digital Egypt Pioneers Initiative (DEPI)** Graduation Project. This repository implements an end-to-end quality validation lifecycle across Desktop Web UI and RESTful API architectures, combining **Page Object Model (POM)** automation, **Manual Functional Test Design**, **REST API Contract Testing**, and **Jira & Xray Agile Test Management**.

---

## 📌 Executive Summary & Project Objectives

This project defines, executes, and automates a multi-tier Quality Assurance strategy for two dedicated Systems Under Test (SUTs) across four Agile sprints:

* **End-to-End Desktop Web UI Validation:** Executing **88 manual functional test cases** across 4 browsers and automating **57 regression test methods** against the [BrowserStack Demo Store](https://bstackdemo.com/) using Java, Selenium WebDriver, TestNG, and POM.
* **RESTful API Contract & Functional Testing:** Performing automated endpoint schema assertion, CRUD operation coverage, and negative scenario validation (**32 API test cases**) on the [Fake Store API](https://fakestoreapi.com) via Postman collections and Newman CLI.
* **Rigorous Defect & Requirements Management:** Enforcing 100% bidirectional traceability across all **8 User Stories** and **120 unique test cases** using **Xray Cloud** and **Atlassian Jira**, tracking **16 logged defects** with full reproduction steps and evidence.

---

## 👥 Dedicated QA Engineering Team

| Name | Role | Core Deliverables / Responsibilities |
| :--- | :--- | :--- |
| **Ahmed HossamEldin Ahmed** | **Team Leader / QC** | Master Test Plan, E2E & Cross-Browser Testing, Automation Framework Architecture, Jira & Xray Management |
| **Yossef Ayman Mohamed** | **QC Engineer** | User Authentication Manual & Automated Suite, Cucumber BDD Scenarios, Defect Logging |
| **Gehad Khamis Mahmoud** | **QC Engineer** | Product Catalog & Filtering Manual & Automated Suite, POM Implementation, Jira Defect Tracking |
| **Wafik Adel Razk** | **QC Engineer** | Shopping Cart & Wishlist Manual & Automated Suite, API Test Design & Execution |
| **Gana EmadEldin** | **QC Engineer** | Checkout Flow & Order History Manual & Automated Suite, API Collection & Documentation |

---

## 🎯 Systems Under Test (SUT)

### 1. Frontend Web UI (Desktop Application)
* **Target SUT:** [BrowserStack Demo Store](https://bstackdemo.com/)
* **Architecture:** Responsive Single-Page Application (SPA) e-commerce storefront.
* **Core Verified Modules:**
  * **Authentication & Session Persistence:** Sign-in workflows, demo credential personas, locked-user handling, and session state across logout/login.
  * **Product Catalog & Dynamic Filtering:** Multi-vendor filtering (`Apple`, `Samsung`, `Google`, `OnePlus`), dynamic price sorting (`Lowest to highest`, `Highest to lowest`), and live counter validation.
  * **Shopping Cart & Wishlist Mechanics:** Item addition/removal, live floating cart badge updates, quantity controls, dynamic subtotal/installment calculations, and wishlist persistence.
  * **Checkout & Order History:** Shipping form boundary/negative assertions, order confirmation, receipt download, and `/orders` history tracking.

### 2. Backend REST API
* **Base Endpoint:** [https://fakestoreapi.com](https://fakestoreapi.com)
* **Services Verified:**
  * `POST /auth/login` — Token generation, valid/invalid payload verification, and HTTP status assertions.
  * `/products` — Full RESTful CRUD coverage (`GET` all products, `GET` by ID, `GET` categories, `POST`, `PUT`, `DELETE`).
  * `/carts` & `/carts/user/:id` — Cart persistence, date-range filtering, and user-specific payload validation.
  * `/users` — User profiles, schema contract checks, and negative boundary cases.

---

## 🚫 Scope Boundaries & Quality Safeguards

| In-Scope Capabilities | Out-of-Scope Limits | Engineering Justification |
| :--- | :--- | :--- |
| **Desktop Web UI Testing** (Manual & Automated) | ❌ **No Mobile Testing** | Focus is placed on desktop browser user journeys; mobile viewports and emulators are excluded. |
| **Cross-Browser Verification** (Chrome, Brave, Edge, Firefox) | ❌ **No Non-Functional / Stress Testing** | Performance benchmarks (JMeter) and security penetration testing are out of scope for functional sign-off. |
| **REST API Contract & Schema Assertions** | ❌ **No Direct Database Querying** | Integrity is evaluated via public API contracts and UI state, preserving clean-room black-box testing principles. |
| **Simulated E-Commerce Checkout Workflows** | ❌ **No Real Financial Transactions** | Payment flows operate exclusively via mock validation forms and simulated order confirmations. |

---

## 🛠️ Technology Stack & Framework Architecture

```text
                       [ TestNG Suite Runner (testng.xml) ]
                                        │
                                        ▼
                        [ Automated Test Classes (57 Tests) ]
             (Authentication | ProductCatalog | Cart_Wishlist | Checkout)
                                        │
                                        ▼
                          [ Page Object Model (8 Pages) ]
                    (Encapsulated Locators & UI Interactions)
                                        │
                                        ▼
                      [ DriverManager & Explicit WaitHelper ]
                   (Selenium WebDriver 4 + Explicit Waits)
                                        │
                                        ▼
                      [ TestNG HTML Reports & Xray Execution ]
