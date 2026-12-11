<div align="center">
  <img src="assets/digital_egypt_pioneers_logo.png" alt="Digital Egypt Pioneers Initiative" width="150" />
  &nbsp;&nbsp;&nbsp;
  <img src="assets/amit_red_square_logo.png" alt="AMIT Learning" width="90" />

  <h1>Enterprise End-to-End QA Framework</h1>
  <p><strong>DEPI Graduation Project · Software Tester Track · AMIT Learning</strong></p>
  <p>Manual Testing &nbsp;·&nbsp; REST API Testing &nbsp;·&nbsp; UI Automation &nbsp;·&nbsp; Test Management</p>

  ![Java](https://img.shields.io/badge/Java-17-ED8B00?style=flat-square&logo=openjdk&logoColor=white)
  ![Selenium](https://img.shields.io/badge/Selenium-4.53.0-43B02A?style=flat-square&logo=selenium&logoColor=white)
  ![TestNG](https://img.shields.io/badge/TestNG-7.12.0-334155?style=flat-square)
  ![Maven](https://img.shields.io/badge/Maven-Build-C71A36?style=flat-square&logo=apachemaven&logoColor=white)
  ![Postman](https://img.shields.io/badge/Postman-API_Testing-FF6C37?style=flat-square&logo=postman&logoColor=white)
  ![Jira](https://img.shields.io/badge/Jira-Xray-0052CC?style=flat-square&logo=jira&logoColor=white)

  <a href="documentation/DEPI_Final_Project_Documentation.pdf"><strong>Documentation</strong></a> &nbsp;·&nbsp;
  <a href="Presentation/DEPI_Final_Defense.pdf"><strong>Presentation</strong></a> &nbsp;·&nbsp;
  <a href="Presentation/Enterprise_QA_Roadmap_Infographic.pdf"><strong>Project Roadmap</strong></a> &nbsp;·&nbsp;
  <a href="#execution-results"><strong>Results</strong></a>
</div>

---

## Project overview

A structured software quality assurance project developed for the **Digital Egypt Pioneers Initiative (DEPI)**. It brings together test planning, manual functional testing, REST API validation, reusable UI automation, defect reporting and requirement traceability in one repository.

The project evaluates two **independent systems under test**. Fake Store API is not the backend of BrowserStack Demo Store.

| System under test | Testing scope | Tools |
| --- | --- | --- |
| [BrowserStack Demo Store](https://bstackdemo.com/) | Authentication, catalog, filters and sorting, cart, wishlist, checkout, order history and end-to-end user journeys | Excel, Selenium WebDriver, TestNG |
| [Fake Store API](https://fakestoreapi.com/) | Authentication, products, carts, users, CRUD operations, response validation and negative scenarios | Postman |

**Objectives:** validate functional behavior, identify and document defects, automate repeatable UI scenarios, and maintain traceability from requirements to recorded test results.

## Project roadmap

<p align="center">
  <a href="Presentation/Enterprise_QA_Roadmap_Infographic.pdf"><img src="assets/Enterprise_QA_Roadmap_Complete.png" alt="Enterprise QA Framework project roadmap, scope, workflow, results and team" width="100%" /></a>
</p>

The project was organized into four phases:

| Phase | Focus | Main outputs |
| --- | --- | --- |
| Sprint 1 | Test planning & requirements | Test plan, scope, requirements and acceptance criteria |
| Sprint 2 | Manual functional testing | 88 test cases, 14 reported UI defects |
| Sprint 3 | REST API testing | 32 test cases, Postman collection, 2 reported API defects |
| Sprint 4 | UI automation | Selenium POM framework, TestNG suite, recorded automation results |

## Execution results

<div align="center">

![Unique test cases](https://img.shields.io/badge/Unique_Test_Cases-120-0F766E?style=for-the-badge)
![Recorded runs](https://img.shields.io/badge/Recorded_Runs-176-2563EB?style=for-the-badge)
![Passed](https://img.shields.io/badge/Passed-160-15803D?style=for-the-badge)
![Failed](https://img.shields.io/badge/Failed-16-B91C1C?style=for-the-badge)

![Pass rate](https://img.shields.io/badge/Overall_Pass_Rate-90.91%25-0F766E?style=for-the-badge)
![Defects](https://img.shields.io/badge/Reported_Defects-16-B45309?style=for-the-badge)
![Requirement coverage](https://img.shields.io/badge/Requirement_Coverage-100%25-2563EB?style=for-the-badge)

</div>

| Testing activity | Recorded runs | Passed | Failed | Pass rate | Xray execution |
| --- | ---: | ---: | ---: | ---: | --- |
| Manual UI testing | 88 | 74 | 14 | 84.09% | `BSTACK-104` |
| REST API testing | 32 | 30 | 2 | 93.75% | `BSTACK-154` |
| UI automation | 56 | 56 | 0 | 100.00% | `BSTACK-162` |
| **Total** | **176** | **160** | **16** | **90.91%** | |

> These figures represent the recorded project executions, not a live test run or a CI status. The 120 unique cases comprise 88 manual and 32 API cases; the 56 recorded automated runs are counted separately. The current Java source contains 57 active TestNG methods. All eight user stories have associated tests, but coverage does not imply that every requirement passed.

**Evidence:** [Xray execution report](Jira/Xray_Reports/Test%20Executions%20Report.csv) · [Requirement traceability report](Jira/Xray_Reports/Requirement%20Traceability%20Report.csv)

## Manual testing

Desktop functional and cross-browser validation of BrowserStack Demo Store, including positive and negative scenarios, state changes and end-to-end checkout flows. Manual browser coverage includes Chrome, Brave, Edge and Firefox.

| Module | Cases | Passed | Failed |
| --- | ---: | ---: | ---: |
| Authentication & accounts | 18 | 15 | 3 |
| Product catalog, filters & sorting | 17 | 15 | 2 |
| Shopping cart & wishlist | 23 | 21 | 2 |
| Checkout & order history | 19 | 14 | 5 |
| E2E integration & cross-browser | 11 | 9 | 2 |
| **Total** | **88** | **74** | **14** |

- [Manual test cases workbook](Manual%20Testing/BrowserStack_Demo_Test_Cases_Team.xlsx)
- [Manual defect report workbook](Manual%20Testing/BrowserStack_Demo_Bug_Report_Team.xlsx)

## REST API testing

Postman requests validate HTTP status codes, JSON responses, data structures, response times and positive/negative behaviors against Fake Store API.

| Module | Cases | Passed | Failed |
| --- | ---: | ---: | ---: |
| Authentication | 5 | 5 | 0 |
| Products | 12 | 11 | 1 |
| Carts | 8 | 8 | 0 |
| Users | 7 | 6 | 1 |
| **Total** | **32** | **30** | **2** |

**Artifacts:** [API test workbook](API%20Testing/FakeStore_API_Test.xlsx) · [Postman collection](API%20Testing/Postman/DEPI_FakeStore_API_Collection.postman_collection.json) · [Postman environment](API%20Testing/Postman/FakeStore_Env.postman_environment.json)

## UI automation architecture

The Java automation framework uses the **Page Object Model (POM)** to separate test logic from page locators and interactions. TestNG manages execution and assertions; Maven manages dependencies and suite execution.

```mermaid
flowchart TD
    A["Maven / TestNG suite"] --> B["Four test classes · 57 active methods"]
    B --> C["Seven Page Objects"]
    B --> D["DriverManager · browser lifecycle"]
    C --> E["WaitHelper · synchronization"]
    C --> F["Selenium WebDriver"]
    E --> F
    D --> F
    F --> G["Firefox · BrowserStack Demo Store"]
```

| Test class | Active methods |
| --- | ---: |
| Authentication | 15 |
| ProductCatalog | 14 |
| Cart_Wishlist | 14 |
| Checkout | 14 |
| **Total** | **57** |

**Implementation:** [Page Objects & WaitHelper](Automation/src/main/java/Pages) · [Test classes](Automation/src/test/java) · [DriverManager](Automation/src/test/java/base/DriverManager.java) · [TestNG suite](Automation/testng.xml) · [Maven configuration](Automation/pom.xml)

A [Gherkin feature specification](Automation/src/test/resources/features/catalog/ProductCatalog.feature) is included for catalog behavior; the executable regression suite is TestNG-based, not a complete Cucumber automation implementation. Automated browser execution currently uses Firefox.

## Test management & traceability

Jira and Xray organize requirements, test cases, test executions and reported defects. The recorded scope includes five epics and eight user stories.

```mermaid
flowchart LR
    A["Epic / User Story"] --> B["Xray Test"] --> C["Test Execution"] --> D["Test Run Result"]
    D --> E["Defect when applicable"]
```

| Evidence | Description |
| --- | --- |
| [Test executions](Jira/Xray_Reports/Test%20Executions%20Report.csv) | Recorded manual, API and automation results |
| [Requirement traceability](Jira/Xray_Reports/Requirement%20Traceability%20Report.csv) | Requirement-to-test and execution mapping |
| [Import CSVs](Jira/Import_CSVs) | 120 test definitions and 16 defect records for Jira/Xray |
| [Evidence screenshots](Jira/Evidence_Screenshots) | Project summary, coverage, execution and backlog evidence |

## Project deliverables

| Deliverable | Open |
| --- | --- |
| Final technical documentation | [PDF](documentation/DEPI_Final_Project_Documentation.pdf) |
| Master test plan | [PDF](documentation/Test%20Plan.pdf) |
| Manual test cases & defect reports | [Folder](Manual%20Testing) |
| API tests & Postman artifacts | [Folder](API%20Testing) |
| Selenium automation framework | [Source code](Automation) |
| Jira & Xray reports | [Folder](Jira) |
| Final defense presentation | [PDF](Presentation/DEPI_Final_Defense.pdf) · [PPTX](Presentation/DEPI_Final_Defense.pptx) |
| Project roadmap infographic | [PDF](Presentation/Enterprise_QA_Roadmap_Infographic.pdf) · [PNG](assets/Enterprise_QA_Roadmap_Complete.png) |

## Enterprise QA Hub — interactive showcase

The companion showcase brings the presentation, documentation, test cases, source code, defect reports, results and project video into a single interface.

<p align="center">
  <img src="assets/QA_Hub_Preview.png" alt="Enterprise QA Hub overview dashboard" width="100%" />
</p>
<p align="center">
  <img src="assets/QA_Hub_API_Preview.png" alt="Enterprise QA Hub API explorer" width="100%" />
</p>

*Screenshots of the local showcase. Hosted showcase and video links will be added once their final sharing locations are confirmed.*

## Getting started

### Run the UI automation suite

Prerequisites: Java 17 or compatible JDK, Maven, Firefox and internet access to the demo site and Maven dependencies.

```bash
git clone https://github.com/AhmedHossamEldin202/DEPI-FinalProject.git
cd DEPI-FinalProject/Automation
mvn test
```

Maven Surefire is configured to execute `testng.xml`. Results from a new run depend on the current external system and local browser environment; generated Maven reports are available under `target/surefire-reports/` when execution completes.

### Run the API tests

1. Open Postman and import the collection and environment linked in the REST API testing section.
2. Select `FakeStore_Env` and confirm that `baseUrl` points to `https://fakestoreapi.com`.
3. Send individual requests or run the collection using Collection Runner.
4. Inspect the response body, HTTP status and post-response assertion results.

External network errors, rate limits and security challenges may affect new executions. Fake Store API is a demo service; mutation responses do not guarantee persistent data changes.

## Repository structure

```text
DEPI-FinalProject/
├── documentation/        # Technical documentation and test plan
├── Manual Testing/       # Manual cases and defect workbook
├── API Testing/          # API workbook, Postman collection and environment
├── Automation/           # Java, Selenium, TestNG and Maven source
├── Jira/                 # Import CSVs, reports and evidence screenshots
├── Presentation/         # Final presentation and infographic
├── assets/               # Branding, roadmap and showcase screenshots
├── .gitignore
└── README.md
```

## Scope and limitations

- Functional black-box testing of public demonstration systems, with manual cross-browser checks and Firefox-based automation.
- No direct access to application source code or databases; unit testing, penetration testing and load/stress testing are outside the project scope.
- Checkout flows use demonstration data, not real financial transactions.
- Recorded results describe the project test executions and do not guarantee a defect-free system or the results of future runs.

## Project team

| Team member | Role |
| --- | --- |
| **Ahmed HossamEldin Ahmed** | Team Leader / QC Engineer |
| **Yossef Ayman Mohamed** | QC Engineer |
| **Gehad Khamis Mahmoud** | QC Engineer |
| **Wafik Adel Razk** | QC Engineer |
| **Gana EmadEldin** | QC Engineer |

The team collaborated on test planning, manual testing, API validation, automation, defect reporting and project documentation.

---

<div align="center">
  <strong>Digital Egypt Pioneers Initiative · AMIT Learning</strong><br />
  Software Tester Track · Graduation Project
</div>
