# OpenCart E-Commerce Automation Framework

## 📌 Project Overview

This project is an automation testing framework developed for the OpenCart e-commerce application using **Java, Selenium WebDriver, and TestNG**.

The framework follows the **Page Object Model (POM)** design pattern to create reusable, maintainable, and organized automation scripts. It also supports data-driven testing, reporting, logging, cross-browser testing, and Selenium Grid execution.

## 🛠️ Technologies & Tools

- **Programming Language:** Java
- **Automation Tool:** Selenium WebDriver
- **Testing Framework:** TestNG
- **Build Management:** Maven
- **Design Pattern:** Page Object Model (POM)
- **Test Data Management:** Apache POI (Excel)
- **Reporting:** Extent Reports
- **Logging:** Log4j2
- **Version Control:** Git & GitHub
- **Cross-Browser Testing:** Chrome, Firefox, Edge
- **Grid Execution:** Selenium Grid with Docker

## 🧪 Test Scenarios Automated

1. **Account Registration**
   - Verify successful registration with valid user details.

2. **Login Functionality**
   - Verify login with valid credentials.
   - Verify login with invalid credentials.

3. **Data-Driven Login Testing**
   - Execute login tests using multiple sets of test data stored in Excel.

4. **Product Search**
   - Verify product search functionality.

5. **Add to Cart**
   - Verify adding products to the shopping cart.

## 🏗️ Framework Architecture

The framework follows the **Page Object Model (POM)** design pattern.

```text
OpencartProject
│
├── src/test/java
│   ├── pageObjects
│   ├── testBase
│   ├── testCases
│   └── utilities
│
├── src/test/resources
│   ├── config.properties.example
│   └── log4j2.xml
│
├── testData
│   └── Opencart_LoginData.example.xlsx
│
├── pom.xml
├── master.xml
├── grouping.xml
├── crossBrowserTesting.xml
├── grid-docker.xml
├── docker-compose.yaml
├── run.bat
└── .gitignore
```

## ⚙️ Framework Features

- **Page Object Model:** Separates page locators and actions from test scripts.
- **Data-Driven Testing:** Uses Excel to maintain and execute tests with multiple datasets.
- **TestNG:** Supports test execution, grouping, and test configuration.
- **Extent Reports:** Generates detailed test execution reports.
- **Logging:** Uses Log4j2 for execution logs.
- **Cross-Browser Testing:** Supports execution across configured browsers.
- **Selenium Grid & Docker:** Provides configuration for distributed test execution.
- **Maven:** Manages project dependencies and build execution.

## 🚀 How to Clone and Execute the Project

### Prerequisites

- Java JDK
- Eclipse IDE or IntelliJ IDEA
- Maven
- Google Chrome / Mozilla Firefox / Microsoft Edge
- Git

### Step 1: Clone the Repository

```bash
git clone https://github.com/Ak-Anksha/Automation_Opencart_Ecommerce.git
```

### Step 2: Import the Project

- Open Eclipse or IntelliJ IDEA.
- Import the project as an existing Maven project.
- Allow Maven to download the required dependencies.

### Step 3: Configure Test Data

- Create a local `config.properties` file using `config.properties.example` as a reference.
- Update the application URL and other required configuration values.
- Configure the Excel test data file using `Opencart_LoginData.example.xlsx` as a reference.

### Step 4: Execute Test Cases

Run the required TestNG XML suite:

- `master.xml`
- `grouping.xml`
- `crossBrowserTesting.xml`
- `grid-docker.xml`

Alternatively, execute using Maven:

```bash
mvn clean test
```

## 📊 Test Reports & Logs

- **Extent Reports:** Review test execution results, including passed and failed test cases.
- **Log4j2:** Capture execution logs for debugging and troubleshooting.

## 👩‍💻 Author

**Akanksha Mishra**

**Skills:** Java | Selenium WebDriver | TestNG | Maven | API Testing

**GitHub:** [Ak-Anksha](https://github.com/Ak-Anksha)

---

⭐ If you find this project useful, feel free to explore the repository!
