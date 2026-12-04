# Test Plan: Sauce Demo E-Commerce

## 1. Introduction
This document covers the testing strategy for the Sauce Demo website (https://www.saucedemo.com).
It serves as a practice project to demonstrate manual and automated QA methodologies.

## 2. Scope of Testing
**In scope:**
* Login functionality (valid, invalid, locked-out users).
* Inventory Page (adding items to the cart).
* Shopping cart badge updates.

**Out of Scope**
*Payment processing (not supported by the demo site).
*User registration.

## 3. Test Environment
* **Browser:** Google Chrome
* **OS:** Windows 11
* **URL:** https://www.saucedemo.com
* **Automation Tool:** Selenium WebDriver 4.27.0, Java 23, Test NG.

## 4. Test Approach
* **Manual Testing:** Exploratory testing to uncover edge cases and UI issues.
* **Automation Testing:** Regression suite built using the Page Object Model (POM) with Explicit Waits to verify critical user flows.