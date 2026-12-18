# SauceDemo – QA Tester – Assignment 

## 1. Project Overview

This project covers manual testing, automation testing, SQL database validation and bug reporting for the SauceDemo web application.

**Application URL:** [https://www.saucedemo.com/](https://www.saucedemo.com/)

The assignment is divided into four major tasks:

1. Manual Testing – Test Case Preparation
2. Automation Testing – Practical Coding
3. SQL – Database Validation
4. Bug Reporting

---

## 2. Task 1 – Manual Testing: Test Case Preparation

Manual testing was performed to validate the major application workflows, including:

- Login
- Product Listing
- Shopping Cart
- Checkout

Test cases cover positive and negative scenarios, invalid and missing inputs, boundary conditions, cart operations and order completion.

**Deliverable: CaseBugsSQL/ksoftpl Tasks - Test Cases/Bug Sheet**

The Excel workbook includes the following information:

- Test Case ID
- Test Scenario
- Preconditions
- Test Steps
- Test Data
- Expected Result
- Actual Result
- Pass/Fail Status

---

## 3. Task 2 – Automation Testing: Practical Coding

Automated test scripts were developed using Selenium WebDriver, Java, TestNG and Extent Report.

The automation covers the following workflows:

### Login

- Successful login using valid credentials.
- Unsuccessful login using invalid credentials.
- Login attempt using locked-out user credentials.

### Shopping Cart

- Adding products to the shopping cart.
- Removing products from the shopping cart.

### Checkout

- Completing an order and verifying the confirmation message.

### Framework and Tools

| Tool / Component   | Purpose                                 |
| ------------------ | --------------------------------------- |
| Java               | Programming language                    |
| Selenium WebDriver | Browser automation                      |
| TestNG             | Test execution and assertions           |
| Maven              | Dependency management                   |
| Page Object Model  | Reusable page methods                   |
| Extent Reports     | Execution reporting                     |
| Listeners          | Capturing test execution status         |
| Annotations        | Test metadata and report categorization |
| Enums              | Reusable wait strategies                |

The framework also includes reusable driver management, configuration handling and Selenium utility methods.

### Execution Steps

1. Import the project into Eclipse as an Existing Maven Project.
2. Download and resolve the required Maven dependencies.
3. The application URL and browser are present in `config.properties`.
4. Execute the TestNG suite using `testng.xml`.(These files are already created)
5. If want to run test scripts individually make sure to entre "No" in isReportYN variable present in config.properties file.

Note - 3 generated reports with steps and screenshot are already present in src\test\resources\report

---

## 4. Task 3 – SQL: Database Validation

SQL queries were prepared based on the hypothetical database structure provided in the assignment.

The following requirements are covered:

1. Retrieve all orders belonging to a particular user.
2. Find users who have never placed an order.
3. Calculate the total number of orders for each user.
4. Find orders containing more than one order item.
5. Identify orders with a total amount greater than ₹5,000.

**Deliverable:** CaseBugsSQL/ksoftpl Sql Tasks

The queries use SELECT, WHERE, JOIN, LEFT JOIN, GROUP BY, HAVING and aggregate functions.

No live database connection was required, as specified in the assignment.

---

## 5. Task 4 – Bug Reporting

Bug reporting was documented in the same Excel workbook used for manual test case preparation.

The bug reports document the identified application issues with relevant details and supporting information.

**Deliverable:** CaseBugsSQL/ksoftpl Tasks - Test Cases/Bug Sheet

---

## 6. Deliverables Summary

| Task   | Description        | Deliverable                      |
| ------ | ------------------ | -------------------------------- |
| Task 1 | Manual Testing     | Excel – Test Cases sheet         |
| Task 2 | Automation Testing | Java Selenium Automation Project |
| Task 3 | SQL Validation     | SQL Queries file                 |
| Task 4 | Bug Reporting      | Excel – Bug Reports sheet        |

---

## 7. Conclusion

This assignment demonstrates a combination of manual testing, Selenium automation, SQL query writing and defect documentation.

The objective is to validate the key SauceDemo application workflows, identify potential defects and provide reusable automation scripts with meaningful assertions and execution reports.
