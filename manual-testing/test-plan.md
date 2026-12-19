# Test Plan: Sauce Demo E-Commerce

## 1. Introduction
This document covers the testing strategy for the Sauce Demo website (https://www.saucedemo.com).
It serves as a practice project to demonstrate manual and automated QA methodologies.

## 2. Scope of Testing
**In scope:**
* Login functionality (valid, invalid, locked-out users, empty username/password).
* Inventory Page (adding and removing items, sorting by price).
* Shopping cart (badge updates, persistence across navigation).
* Cart page navigation.
* Checkout flow (shipping info -> finish -> confirmation).
* Logout functionality.
* Error handling for invalid URLs.
* Known UI bugs for the 'problem_user' account.

**Out of Scope:**
* Payment processing (not supported by the demo site).
* User registration.
* Cross-browser testing.
* Performance and load testing.

## 3. Test Environment
* **Browser:** Google Chrome
* **OS:** Windows 11
* **URL:** https://www.saucedemo.com
* **Automation Tool:** Selenium WebDriver 4.27.0, Java 23, TestNG.
* **Build tool:** Maven
* **Test runner:** IntelliJ IDEA TestNG runner

## 4. Test Approach
* **Manual Testing:** Exploratory testing to uncover edge cases and UI issues.
* **Automation Testing:** Regression suite built using the Page Object Model (POM) with Explicit Waits to verify critical user flows.