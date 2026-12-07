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
[![Google Drive](https://img.shields.io/badge/Google_Drive-Project_Archive-4285F4?style=for-the-badge&logo=googledrive&logoColor=white)](https://drive.google.com/drive/folders/12Nj-HkpWolq6-1CPhiB_-ApLim4x_VYr?usp=sharing)

An enterprise-grade Quality Assurance and Automation Testing ecosystem engineered for the **Digital Egypt Pioneers Initiative (DEPI)** Graduation Project. This repository implements an end-to-end quality validation lifecycle across Desktop Web UI and RESTful API architectures, combining **Page Object Model (POM)** automation, **Manual Functional Test Design**, **REST API Contract Testing**, and **Jira & Xray Agile Test Management**.

> 📂 **Complete Deliverables & Demo Archive (Google Drive):** [Access Documentation, Excel Sheets, Reports & Video Demos](https://drive.google.com/drive/folders/12Nj-HkpWolq6-1CPhiB_-ApLim4x_VYr?usp=sharing)

---

## 📌 Executive Summary & Project Objectives

This project defines, executes, and automates a multi-tier Quality Assurance strategy for two dedicated Systems Under Test (SUTs) across four Agile sprints:

* **End-to-End Desktop Web UI Validation:** Executing **88 manual functional test cases** across 4 browsers and automating **59 regression `@Test` methods** (`56` linked Xray test cases) against the [BrowserStack Demo Store](https://bstackdemo.com/) using Java, Selenium WebDriver, TestNG, and POM.
* **RESTful API Contract & Functional Testing:** Performing automated endpoint schema assertion, CRUD operation coverage, and negative scenario validation (**32 API test cases**) on the [Fake Store API](https://fakestoreapi.com) via Postman collections and Newman CLI.
* **Rigorous Defect & Requirements Management:** Enforcing 100% bidirectional traceability across all **8 User Stories** and **120 unique test cases** using **Xray Cloud** and **Atlassian Jira**, tracking **16 logged defects** with full reproduction steps and evidence.

---

## 👥 Dedicated QA Engineering Team & Specialization

| Name | Role | Core Deliverables / Responsibilities |
| :--- | :--- | :--- |
| **Ahmed HossamEldin Ahmed** | **Team Leader / QC** | Master Test Plan, E2E & Cross-Browser Manual Testing, REST API Testing & Postman Execution, Jira & Xray Management |
| **Yossef Ayman Mohamed** | **QC Engineer** | User Authentication (Manual UI) & Core UI Automation Engineer (Java / Selenium POM & TestNG) |
| **Gehad Khamis Mahmoud** | **QC Engineer** | Product Catalog & Filtering (Manual UI) & Core UI Automation Engineer (Java / Selenium POM & TestNG) |
| **Wafik Adel Razk** | **QC Engineer** | Shopping Cart & Wishlist (Manual UI) & REST API Testing Engineer (Fake Store API Design & Execution) |
| **Gana EmadEldin** | **QC Engineer** | Checkout Flow & Order History (Manual UI) & REST API Testing Engineer (Postman Collections & API Docs) |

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

                           [ TestNG Suite Runner (testng.xml) ]
                                            │
                                            ▼
                           [ Automated Test Classes (59 @Tests) ]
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

* **Programming Language:** Java 17 (LTS)
* **Build & Dependency Management:** Apache Maven
* **Web UI Automation:** Selenium WebDriver 4.x with Page Object Model (POM)
* **Test Runner & Assertions:** TestNG 7.x (`testng.xml` suite orchestration)
* **BDD Feature Specifications:** Gherkin `.feature` documentation (`ProductCatalog.feature`)
* **API Testing Engine:** Postman Desktop & Newman CLI
* **Test & Defect Management:** Atlassian Jira Agile + Xray Cloud + Microsoft Excel Workbooks

---

## 📁 Repository Directory Structure

    DEPI-FinalProject/
    │
    ├── documentation/
    │   ├── DEPI Graduation Project - Test Plan.pdf         # Approved Master QA Test Plan
    │   └── README.md
    │
    ├── Manual Testing/
    │   ├── BrowserStack_Demo_Test_Cases_Team.xlsx          # 88 Manual UI Test Cases across 5 modules
    │   ├── BrowserStack_Demo_Bug_Report_Team.xlsx          # 14 Logged UI Defects mapped to Jira
    │   └── README.md
    │
    ├── API Testing/
    │   ├── FakeStore_API_Test.xlsx                         # 32 REST API Test Cases & 2 Defect Logs
    │   ├── Postman/
    │   │   ├── DEPI_FakeStore_API_Collection.postman_collection.json
    │   │   └── FakeStore_Env.postman_environment.json
    │   └── README.md
    │
    ├── Automation/
    │   ├── pom.xml                                         # Maven build & Surefire TestNG configuration
    │   ├── testng.xml                                      # Full regression suite XML runner
    │   ├── src/
    │   │   ├── main/java/Pages/                            # 8 Page Object Model (POM) classes
    │   │   └── test/
    │   │       ├── java/                                   # DriverManager & 4 TestNG test suites (59 @Tests)
    │   │       └── resources/features/catalog/             # Gherkin BDD feature specification
    │   └── README.md
    │
    ├── Jira/
    │   ├── Import_CSVs/                                    # Bulk CSV imports (120 Test Cases & 16 Bugs)
    │   ├── Xray_Reports/                                   # Exported RTM & Test Executions CSV reports
    │   ├── Evidence_Screenshots/                           # Xray Coverage, Executions & Jira Summary screenshots
    │   └── README.md
    │
    └── README.md                                           # Main project documentation

---

## 📅 Agile Sprints & Execution Summary

The project was delivered across four structured sprints in Jira (`BSTACK`) with full Xray execution tracking:

| Sprint | Phase | Xray Execution | Executed | Passed | Failed | Pass Rate | Key Deliverables & Milestones |
| :--- | :--- | :---: | :---: | :---: | :---: | :---: | :--- |
| **Sprint 1** | **Test Planning & Setup** | — | — | — | — | — | Master QA Test Plan approved (`PDF`), 8 User Stories created in Jira. |
| **Sprint 2** | **Manual UI Testing** | `BSTACK-104` | 88 | 74 | 14 | **84.09%** | Executed 88 cross-browser UI cases; logged **14 UI Bugs** in Excel & Jira. |
| **Sprint 3** | **REST API Testing** | `BSTACK-154` | 32 | 30 | 2 | **93.75%** | Executed 32 FakeStore API tests (Ahmed, Wafik & Gana); logged **2 API Bugs** (`BSTACK-155`, `BSTACK-156`). |
| **Sprint 4** | **UI Automation** | `BSTACK-162` | 56 | 56 | 0 | **100%** | Built Java/Selenium POM framework (Yossef & Gehad — **59 `@Test` methods**) & exported RTM. |

---

## 📊 Team RACI Matrix

* **R = Responsible** (Performs the activity)
* **A = Accountable** (Owns overall outcome and quality)
* **C = Consulted** (Provides input and review)
* **I = Informed** (Updated on progress)

| Project Activity / Deliverable | Ahmed Hossam | Yossef Ayman | Gehad Khamis | Wafik Adel | Gana Emad |
| :--- | :---: | :---: | :---: | :---: | :---: |
| **Test Plan, Scope & RACI Governance** | **A / R** | C | C | I | I |
| **Manual UI Test Case Design & Execution** | **A / R** | **R** | **R** | **R** | **R** |
| **REST API Test Design & Postman Collections** | **A / R** | I | I | **R** | **R** |
| **Java / Selenium POM Automation Framework** | **A** | **R** | **R** | I | I |
| **Jira & Xray Traceability & Defect Sync** | **A / R** | C | C | C | C |
| **Final Documentation, Defense & Sign-Off** | **A / R** | **R** | **R** | **R** | **R** |

---

## 🐞 Defect Management & Jira Workflow

All **16 discovered defects** (14 UI + 2 API) are documented in the Excel Bug Logs and tracked in Jira under project key **`BSTACK`**:

### 1. Defect Severity Classification
* **Blocker:** Prevents testing or obstructs a critical business flow with no workaround.
* **Critical / High:** Major failure in core functionality with severe business impact and no workaround (e.g., cross-account cart persistence `BUG_002`, empty cart checkout bypass `BUG_014`).
* **Medium:** Significant functional failure where a workaround exists or impact is isolated (e.g., API returning `200 OK` with empty/null body on `GET /products/9999` and `GET /users/9999`).
* **Low / Minor:** Cosmetic alignment or minor UX inconvenience.

### 2. Jira Defect Lifecycle Workflow

       [ Open ] ────────► [ In Progress ] ────────► [ Fixed ]
          ▲                                             │
          │                                             ▼
          └────────── [ Reopened ] ◄─────────────── [ Retest ]
                                                        │
                                                        ▼
                                                    [ Closed ]

---

## 🚦 Quality Gates: Entry & Exit Criteria

### Entry Criteria
* Approved Master Test Plan and agreed scope signed off.
* Target SUTs (`https://bstackdemo.com/` and `https://fakestoreapi.com`) accessible and operational.
* Test automation environment configured (Java 17+, Maven, Selenium 4, TestNG, Postman).

### Exit Criteria
* **100% Requirements Coverage** achieved across all 8 User Stories in Xray.
* **Zero (0) Unresolved Blocker defects** remaining at project closure.
* 100% of planned manual test cases (**88 UI + 32 API = 120**) executed and logged.
* Core UI regression suite (**59 automated `@Test` methods**) implemented and passing.

---

## ⚙️ How to Set Up and Run the Project

### Prerequisites
* **Java Development Kit (JDK):** Version 17 or higher
* **Apache Maven:** Version 3.8+
* **Browsers:** Mozilla Firefox / Google Chrome
* **Node.js & Newman (Optional for CLI API execution):**

      npm install -g newman newman-reporter-htmlextra

### 1. Clone the Repository (or Access Google Drive Archive)
* **GitHub Repository:** `https://github.com/AhmedHossamEldin202/DEPI-FinalProject`
* **Google Drive Deliverables Folder:** `https://drive.google.com/drive/folders/12Nj-HkpWolq6-1CPhiB_-ApLim4x_VYr?usp=sharing`

      git clone https://github.com/AhmedHossamEldin202/DEPI-FinalProject.git
      cd DEPI-FinalProject

### 2. Execute Automated UI Regression Tests (TestNG + Maven)

      cd Automation
      mvn clean test

*After execution, open `Automation/target/surefire-reports/emailable-report.html` to view the TestNG HTML summary report.*

### 3. Execute Automated API Tests via Newman CLI

      newman run "API Testing/Postman/DEPI_FakeStore_API_Collection.postman_collection.json" \
        -e "API Testing/Postman/FakeStore_Env.postman_environment.json" \
        --reporters cli,htmlextra \
        --reporter-htmlextra-export reports/api-report.html
