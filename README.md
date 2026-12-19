# saucedemo-qa-project

Manual and automated test suite for the [Sauce Demo](https://www.saucedemo.com)
e-commerce demo site, built as a QA practice project.

## Tech Stack

| Tool | Version |
| :--- | :--- |
| Java | 23 |
| Selenium WebDriver | 4.27.0 |
| TestNG | 7.10.2 |
| Maven | 3.9.16 |
| Browser | Google Chrome |
| IDE | IntelliJ IDEA |

## Project Structure
```text
saucedemo-qa-project/
├── docs/
│ ├── test-cases.md
│ └── test-plan.md
├── src/
│ ├── main/java/pages/  #POM classes
│ │ ├── CheckoutPage.java
│ │ ├── InventoryPage.java
│ │ └── LoginPage.java
│ └── test/java/tests/
│   └── LoginTest.java  #13 automated test methods
├── target/
├── .gitignore
├── pom.xml
└── README.md
```

## Getting Started

### Prerequisites
* Java installed (`23`)
* Maven installed (`3.9.16`)
* Google Chrome installed
* ChromeDriver is managed automatically by Selenium Manager

### Run the tests

**From IntelliJ:**
1. Open the project
2. Right-click `src/test/java/tests/LoginTest.java`
3. Select **Run 'LoginTest'**

**From the command line:**

```bash
mvn test