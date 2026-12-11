<div align="center">
  <h1>REST API Testing</h1>
  <p><strong>Enterprise End-to-End QA Framework · DEPI · AMIT Learning</strong></p>
  <p>Sprint 3 · Fake Store API</p>
  <a href="../README.md">Back to project overview</a>
</div>

---

![Postman](https://img.shields.io/badge/Postman-API_Testing-FF6C37?style=flat-square&logo=postman&logoColor=white)
![REST](https://img.shields.io/badge/API-REST-2563EB?style=flat-square)
![Recorded pass rate](https://img.shields.io/badge/Recorded_Pass_Rate-93.75%25-0F766E?style=flat-square)

## Overview

REST API validation against [Fake Store API](https://fakestoreapi.com/) using Postman, environment variables and JavaScript post-response assertions. This is an independent system under test, not the backend of BrowserStack Demo Store.

## Recorded execution results

| Collection folder | Test IDs | Cases | Passed | Failed |
| --- | --- | ---: | ---: | ---: |
| Authentication | `API_AUTH_001–005` | 5 | 5 | 0 |
| Products | `API_PROD_001–012` | 12 | 11 | 1 |
| Carts | `API_CART_001–008` | 8 | 8 | 0 |
| Users | `API_USER_001–007` | 7 | 6 | 1 |
| **Total** | | **32** | **30** | **2** |

**Recorded pass rate:** 93.75% · **Xray execution:** `BSTACK-154`.

## Validation scope

- GET, POST, PUT, PATCH and DELETE operations where supported.
- Authentication, resource retrieval, filtering and mutation responses.
- HTTP status codes, JSON structure, payload values and response-time checks.
- Positive and negative scenarios, including invalid resource IDs.

## Recorded defects

| Bug | Test | Endpoint | Expected | Recorded actual |
| --- | --- | --- | --- | --- |
| `BUG_API_001` (`BSTACK-155`) | `API_PROD_003` | `GET /products/9999` | 404 Not Found | 200 OK, empty body |
| `BUG_API_002` (`BSTACK-156`) | `API_USER_003` | `GET /users/9999` | 404 Not Found | 200 OK, null body |

Both are documented as Minor severity and Medium priority. The expected behavior is based on the project test cases. The current Postman scripts for these two tests accept either 404 or an empty/null body; therefore a new assertion result may differ from the recorded failed case status.

## Artifacts

| File | Description |
| --- | --- |
| [API test workbook](FakeStore_API_Test.xlsx) | Summary_Dashboard, API_Test_Cases and Bug_Reports_Log |
| [Postman collection](Postman/DEPI_FakeStore_API_Collection.postman_collection.json) | 32 requests organized into four folders |
| [Postman environment](Postman/FakeStore_Env.postman_environment.json) | Environment configuration |
| [Xray execution report](../Jira/Xray_Reports/Test%20Executions%20Report.csv) | Recorded execution results |

## Run in Postman

1. Import the collection and environment files.
2. Select `FakeStore_Env` and verify `baseUrl` is `https://fakestoreapi.com`.
3. Select an individual request and click **Send**, or run the collection using Collection Runner.
4. Inspect the status code, response body, and **Test Results**. Review assertions under **Scripts → Post-response**.
5. Compare the new results with the expected behavior in the workbook.

> Recorded results are not live assertion counts. A request can have multiple assertions. External network errors and security challenges may affect execution. Demo mutation responses do not establish persistent database changes.
