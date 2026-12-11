<div align="center">
  <h1>Manual Functional Testing</h1>
  <p><strong>Enterprise End-to-End QA Framework · DEPI · AMIT Learning</strong></p>
  <p>Sprint 2 · BrowserStack Demo Store</p>
  <a href="../README.md">Back to project overview</a>
</div>

---

![Manual testing](https://img.shields.io/badge/Testing-Manual-2563EB?style=flat-square)
![Excel](https://img.shields.io/badge/Artifacts-Excel-217346?style=flat-square)
![Recorded pass rate](https://img.shields.io/badge/Recorded_Pass_Rate-84.09%25-0F766E?style=flat-square)

## Overview

Black-box functional testing of the [BrowserStack Demo Store](https://bstackdemo.com/) covering desktop e-commerce workflows, positive and negative scenarios, and cross-browser checks.

## Recorded execution results

| Module | Cases | Passed | Failed |
| --- | ---: | ---: | ---: |
| Authentication & accounts | 18 | 15 | 3 |
| Product catalog, filters & sorting | 17 | 15 | 2 |
| Shopping cart & wishlist | 23 | 21 | 2 |
| Checkout & order history | 19 | 14 | 5 |
| E2E integration & cross-browser | 11 | 9 | 2 |
| **Total** | **88** | **74** | **14** |

**Recorded pass rate:** 84.09% · **Xray execution:** `BSTACK-104`.

## Test scope

- Authentication: valid/invalid sign-in, locked users and session behavior.
- Catalog: vendor filtering and price sorting.
- Cart and wishlist: item addition/removal, quantities, totals and favourites.
- Checkout: shipping form validation, confirmation and order history.
- End-to-end user journeys and manual browser compatibility checks (Chrome, Brave, Edge and Firefox; Windows desktop).

## Defect reporting

The defect workbook records 14 UI defects: 4 High, 6 Medium and 4 Low severity. The workbook records 13 Open and 1 Blocked; these are historical workbook statuses, not live Jira statuses.

Each report includes reproduction steps, expected and actual results, severity, priority, environment and the related test case ID.

## Artifacts

| File | Description |
| --- | --- |
| [Test cases workbook](BrowserStack_Demo_Test_Cases_Team.xlsx) | 88 cases across five module worksheets, plus a reusable template |
| [Defect report workbook](BrowserStack_Demo_Bug_Report_Team.xlsx) | 14 defect records, plus a reporting template |
| [Jira & Xray evidence](../Jira/README.md) | Import CSVs, execution reports and traceability |
| [Master test plan](../documentation/Test%20Plan.pdf) | Scope, approach and planning |

## How to review or execute

1. Open the test cases workbook and select the relevant module worksheet (exclude the template from counts).
2. Review preconditions, test data, steps and expected results.
3. Open the demo site in the required browser and execute the steps.
4. Capture the actual result and record Pass, Fail or Blocked as appropriate.
5. Document reproducible defects and link them to the associated test case in Jira/Xray.

> The results above are recorded project evidence. A new execution may produce different results because the target is an external demo application.
