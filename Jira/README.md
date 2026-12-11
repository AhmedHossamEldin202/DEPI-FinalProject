<div align="center">
  <h1>Jira & Xray Test Management</h1>
  <p><strong>Enterprise End-to-End QA Framework · DEPI · AMIT Learning</strong></p>
  <p>Agile planning · Execution evidence · Requirement traceability</p>
  <a href="../README.md">Back to project overview</a>
</div>

---

![Jira](https://img.shields.io/badge/Jira-Issue_Management-0052CC?style=flat-square&logo=jira&logoColor=white)
![Xray](https://img.shields.io/badge/Xray-Test_Management-0891B2?style=flat-square)
![Coverage](https://img.shields.io/badge/User_Story_Coverage-8%2F8-0F766E?style=flat-square)

## Overview

Project `BSTACK` consolidates planning, test definitions, defect records and recorded execution results for the two independent systems under test.

```mermaid
flowchart LR
    A["Epic / User Story"] --> B["Xray Test"] --> C["Test Execution"] --> D["Test Run Result"]
    D --> E["Defect reporting when applicable"]
```

## Project roadmap & recorded results

| Phase | Execution | Runs | Passed | Failed | Pass rate |
| --- | --- | ---: | ---: | ---: | ---: |
| Sprint 1 — Planning | — | — | — | — | — |
| Sprint 2 — Manual UI | `BSTACK-104` | 88 | 74 | 14 | 84.09% |
| Sprint 3 — REST API | `BSTACK-154` | 32 | 30 | 2 | 93.75% |
| Sprint 4 — UI automation | `BSTACK-162` | 56 | 56 | 0 | 100% |
| **Total** | | **176** | **160** | **16** | **90.91%** |

## Traceability

- 5 epics and 8 user stories in the recorded project scope.
- 120 unique manual and API test definitions (88 + 32).
- All 8 user stories have associated tests: 100% user-story coverage.
- Recorded story status: 1 OK and 7 NOK. Coverage is not a requirement pass rate.
- 16 defect records in the import artifacts (14 UI and 2 API). This is not a claim that all are currently open or linked to every execution in live Jira.

## Import artifacts

| File | Purpose |
| --- | --- |
| [Manual tests](Import_CSVs/Xray_Sprint2_88_Test_Cases.csv) | 88 test definitions |
| [Manual defects](Import_CSVs/Jira_Sprint2_14_Bugs.csv) | 14 UI defect records |
| [API tests](Import_CSVs/Xray_Sprint3_32_API_Test_Cases.csv) | 32 test definitions |
| [API defects](Import_CSVs/Jira_Sprint3_2_API_Bugs.csv) | 2 API defect records |

## Exported reports

- [Test Executions Report](Xray_Reports/Test%20Executions%20Report.csv) — recorded test runs and outcomes.
- [Requirement Traceability Report](Xray_Reports/Requirement%20Traceability%20Report.csv) — epic/story and test/run relationships.

## Project evidence

| Screenshot | Description |
| --- | --- |
| [Execution list](Evidence_Screenshots/01_Test_Executions_List.png) | Recorded test executions |
| [Coverage report](Evidence_Screenshots/02_Test_Coverage_Report.png) | Requirement coverage evidence |
| [Filtered backlog](Evidence_Screenshots/03_Backlog_Filtered.png) | Historical backlog view |
| [Project summary](Evidence_Screenshots/04_Jira_Project_Summary.png) | Historical project overview |

## Review workflow

Open the exported reports to review historical results without requiring a Jira account. In an authorized Jira/Xray workspace, use project search and execution keys to inspect live issue details. The CSV imports are retained as project evidence; do not re-import into the original project without checking for duplicates and field mappings.

> The screenshots and exports are historical evidence, not a live integration or a guarantee of current issue or sprint status.
