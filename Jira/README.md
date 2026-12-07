# Jira & Xray Agile Test Management — DEPI Graduation Project

![Jira](https://img.shields.io/badge/Atlassian-Jira_Agile-0052CC?style=for-the-badge&logo=jira&logoColor=white)
![Xray](https://img.shields.io/badge/Test_Management-Xray_Cloud-00A3BF?style=for-the-badge)
![Requirements Coverage](https://img.shields.io/badge/Requirements_Coverage-100%25_(8%2F8_Stories)-28a745?style=for-the-badge)
![Sprints](https://img.shields.io/badge/Sprints_Completed-4%2F4-blue?style=for-the-badge)

This directory contains all **Agile Test Management** artifacts, bulk CSV imports, **Xray Requirement Traceability Matrix (RTM)** exports, and visual execution evidence for the **BrowserStack Demo QA Project (`BSTACK`)** across all four project sprints.

---

## Agile Sprint & Execution Summary

| Sprint & Testing Phase | Xray Execution Key | Executed Cases | Passed | Failed | Pass Rate | Logged Defects |
| :--- | :---: | :---: | :---: | :---: | :---: | :---: |
| **Sprint 1:** Master Test Plan & Backlog Setup | — | — | — | — | — | 8 User Stories Planned |
| **Sprint 2:** Manual UI Functional Testing | `BSTACK-104` | 88 | 74 | 14 | **84.09%** | 14 UI Bugs |
| **Sprint 3:** REST API Testing (FakeStore API) | `BSTACK-154` | 32 | 30 | 2 | **93.75%** | 2 API Bugs (`BSTACK-155`, `BSTACK-156`) |
| **Sprint 4:** Automated UI Regression (Selenium + TestNG) | `BSTACK-162` | 56 | 56 | 0 | **100%** | Automated Regression Suite |

* **Total Unique Test Cases in Xray Repository:** **120** (88 Web UI + 32 REST API)
* **Requirements Traceability Coverage:** **100%** across all **8 User Stories** (5 Web UI Stories + 3 API Stories)
* **Active Defect Backlog:** **16 Open Bugs** tracked with full reproduction steps, severity/priority classification, and bidirectional test case references

---

## Directory Structure

```text
Jira/
├── Import_CSVs/
│   ├── Xray_Sprint2_88_Test_Cases.csv
│   ├── Jira_Sprint2_14_Bugs.csv
│   ├── Xray_Sprint3_32_API_Test_Cases.csv
│   └── Jira_Sprint3_2_API_Bugs.csv
├── Xray_Reports/
│   ├── Requirement Traceability Report.csv
│   └── Test Executions Report.csv
├── Evidence_Screenshots/
│   ├── 01_Test_Executions_List.png
│   ├── 02_Test_Coverage_Report.png
│   ├── 03_Backlog_Filtered.png
│   └── 04_Jira_Project_Summary.png
└── README.md
