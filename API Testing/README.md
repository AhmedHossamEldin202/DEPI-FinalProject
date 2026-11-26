# DEPI Graduation Project — Sprint 3: Fake Store API Testing

![Postman](https://img.shields.io/badge/Tool-Postman-FF6C37?style=for-the-badge&logo=postman&logoColor=white)
![REST API](https://img.shields.io/badge/Testing-REST%20API-005571?style=for-the-badge)
![Pass Rate](https://img.shields.io/badge/Pass%20Rate-93.75%25-28a745?style=for-the-badge)
![Status](https://img.shields.io/badge/Sprint%203-Completed-blue?style=for-the-badge)

## Overview
This folder contains the API testing deliverables for **Sprint 3** of the **Digital Egypt Pioneers Initiative (DEPI)** Software Testing Graduation Project. Testing was executed against the **Fake Store API** (`https://fakestoreapi.com`) using **Postman** with automated JavaScript assertions (`Post-response` scripts) and environment variables (`FakeStore_Env`).

* **Target SUT:** `https://fakestoreapi.com`
* **Testing Tool:** Postman
* **Exit Criteria:** `>= 90%` Pass Rate & `0` Blocker/Critical Bugs *(Met)*

---

## Execution Summary

| Metric | Value |
| :--- | :---: |
| **Total Test Cases** | 32 |
| **Passed** | 30 |
| **Failed** | 2 |
| **Blocked / Not Executed** | 0 |
| **Pass Rate** | **93.75%** |
| **Overall Completion** | **100%** |

### Breakdown by Module

| Module | Test IDs | Total | Passed | Failed |
| :--- | :--- | :---: | :---: | :---: |
| **01_Authentication** | `API_AUTH_001` – `API_AUTH_005` | 5 | 5 | 0 |
| **02_Products** | `API_PROD_001` – `API_PROD_012` | 12 | 11 | 1 |
| **03_Carts** | `API_CART_001` – `API_CART_008` | 8 | 8 | 0 |
| **04_Users** | `API_USER_001` – `API_USER_007` | 7 | 6 | 1 |
| **Total** | — | **32** | **30** | **2** |

---

## Logged Defects (REST Contract Violations)

| Bug ID | Related Test ID | Endpoint | Summary | Severity | Priority | Status |
| :--- | :--- | :--- | :--- | :---: | :---: | :---: |
| `BUG_API_001` | `API_PROD_003` | `GET /products/9999` | Returns `200 OK` with empty body instead of `404 Not Found` | Minor | P3 - Medium | Open |
| `BUG_API_002` | `API_USER_003` | `GET /users/9999` | Returns `200 OK` with `null` body instead of `404 Not Found` | Minor | P3 - Medium | Open |

---

## Folder Structure

```text
API Testing/
├── DEPI_FakeStore_API_Collection.postman_collection.json
├── FakeStore_Env.postman_environment.json
├── DEPI_FakeStore_API_Test_Cases_Updated.xlsx
└── README.md
