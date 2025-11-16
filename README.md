# 🚀 Keyword-Driven Automation Framework

A **modular, scalable, and enterprise-ready Keyword-Driven Test Automation Framework** built using **Selenium Java**, **TestNG**, **Apache POI**, and **Page Object Model (POM)**. This framework enables testers to design automation scripts using simple **keywords** and **Excel sheets**, making it easy to maintain and extend.

---

## 📌 Project Overview

This automation framework follows the **Keyword-Driven Testing Approach**, where each action is represented as a keyword, and test flows are controlled using Excel inputs. Testers can design end-to-end scenarios without modifying code.

---

## 🧱 Architecture & Folder Structure

```
KeywordDriven/
 ├── src/main/java
 │   ├── base
 │   ├── keywords
 │   ├── utils
 │   ├── pages
 │
 ├── src/test/java
 │   └── testcases
 │
 ├── testdata
 │   └── TestSteps.xlsx
 │
 ├── config
 │   └── config.properties
 │
 ├── reports
 │
 ├── pom.xml
```

### 🔹 **base/**

Contains the browser initialization, configuration loader, and parent classes.

### 🔹 **keywords/**

Includes reusable keyword actions such as:

* click
* type
* getText
* selectDropdown
* verifyTitle
* wait
* navigate

### 🔹 **utils/**

Utility classes for:

* ExcelReader (Apache POI)
* WebDriverWait helper
* Logger

### 🔹 **testcases/**

Runner class that reads steps from Excel and executes keywords.

### 🔹 **testdata/**

Excel sheet containing:

* TestCaseID
* StepDescription
* Keyword
* LocatorType
* LocatorValue
* TestData

---

## ⚙️ Technology Stack

* **Java 8+**
* **Selenium WebDriver 4.x**
* **TestNG**
* **Apache POI**
* **Page Object Model (POM)**
* **Extent Reports** / Allure (optional)

---

## 🧪 How the Framework Works

1. Test steps are written inside an **Excel sheet**.
2. TestNG test reads the Excel row-by-row.
3. For each row:

   * Fetch Keyword
   * Fetch Locator Type & Value
   * Fetch TestData
4. Execute the mapped keyword method.
5. Generate execution report.

---

## 📄 Sample Test Step (Excel)

| TestCaseID | Description    | Keyword | LocatorType | LocatorValue          | TestData    |
| ---------- | -------------- | ------- | ----------- | --------------------- | ----------- |
| TC01       | Enter Username | type    | id          | usernameField         | admin       |
| TC01       | Enter Password | type    | id          | passwordField         | Welcome@123 |
| TC01       | Click Login    | click   | xpath       | //button[@id='login'] |             |

---

## ▶️ How to Run the Project

### **Option 1: From IDE (Eclipse/IntelliJ)**

1. Clone the repository
2. Install dependencies: `mvn clean install`
3. Update config.properties
4. Run the TestNG XML file

### **Option 2: Using Maven**

```
mvn clean test
```

---

## 📊 Reporting

Integrated with:

* **Extent Reports** for HTML reports
* OR can be extended to **Allure Reports**

Reports include:

* Test steps execution
* Screenshots
* Fail/Pass logs

---

## 🛠️ Enhancements Planned

* Add Allure reporting
* Add screenshot on pass/fail
* Integrate Jenkins CI/CD pipeline
* Add Parallel Test Execution support
* Add Data-Driven + Keyword Driven Hybrid support

---

## 🤝 Contribution Guidelines

Want to improve the framework? Contributions are welcome!

1. Fork the repo
2. Create a new branch
3. Commit changes
4. Create a Pull Request

---

## 👨‍💻 Author

**Vinoth Kumar S**
SDET | Test Automation Engineer
Passionate about building scalable test automation frameworks.

---

## ⭐ If you like this project

Please **star ⭐ the repository** and support the work!
