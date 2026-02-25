# **RAILWAY TEST AUTOMATION FRAMEWORK**

### OVERVIEW

*This is my personal project in my automation testing internship course (2026) at [AGEST VIETNAM](https://www.agest.vn/).*

This project builds a Selenium-based test automation framework using Java, TestNG, and Maven. It follows the Page Object Model, generates Allure and TestNG reports, and supports data-driven testing via TestNG DataProvider.

*AUT: [Safe Railway](http://saferailway.somee.com/)*

*Test cases:  * **Testcase.xlsx** file at root folder*

### TABLE OF CONTENTS
* [OVERVIEW](#OVERVIEW)  
* [TECHNOLOGIES & FRAMEWORK](#TECHNOLOGIES-AND-FRAMEWORK)
* [INSTALLATION](#INSTALLATION) 
* [FOLDER STRUCTURE](#FOLDER-STRUCTURE) 
* [TEST DESIGN APPROACH](#TEST-DESIGN-APPROACH) 
* [TEST RUNNING](#TEST-RUNNING)
* [REPORT](#REPORT)
* [AUTHOR](#AUTHOR) 

### TECHNOLOGIES AND FRAMEWORK
* Java 
* Maven 
* Selenium WebDriver
* TestNG 
* POM (Page Object Models)
* Data provider
* Log4j2
* Allure report
* Data-driven testing (TestNG DataProvider)

### INSTALLATION

* Clone the repository: 

``` bash
git clone https://github.com/bichdao090202/MavenSelenium.git
```

* Open project on IntelliJ or another IDE.

### FOLDER STRUCTURE

```
root
├── Constant
├── Business
├── Data
├── DataObjects
├── Enums
├── PageObjects
├── TestCases
├── Common
```

* **Constant**: Define constant variables.
* **Business**: Represents real user workflows in the system.
* **Data**: Provides reading data from file.
    * loader → load raw data
    * reader → read data from file
    * mapper → convert data to objects
    * provider → supply data to tests
* **DataObjects**: Define domain objects used in tests. Examples: Account, Ticket,...
* **Enums**: Stores enumerations used across the project. Examples: MenuItem, RailwayStation, SeatType
* **PageObjects**: Define all elements and methods used on each page.
    * guerrillaemail package
    * railway package: Contains all Railway application pages. GeneralPage is an abstract base class. Other page classes inherit from GeneralPage
* **TestCases**: Contains all test implementations.
    * TestBase (abstract class)
    * All test classes inherit from TestBase
* **Common**: Define wrapper classes of control, helper/utils classes, and management classes. Examples: ElementUtil, WaitUtil, Log, BrowserUtil

### TEST DESIGN APPROACH
- Page Object Model architecture
- Business layer abstraction
- Data-driven testing using TestNG DataProvider

### TEST RUNNING
There are 2 ways to run this project:

* Run tests from test classes in root/TestCases/railway package:

    Example: root/TestCase/railway/LoginTest

* Run test at testng.xml file

### REPORT
**Allure Report:**
* Generate report:

``` 
allure generate allure-results --clean -o allure-report
```

* Open report:

``` 
allure open allure-report
```

** Allure Report Overview ** 

![Allure Report Overview](image/allure-report-overview.png)

** Allure Step Logs **

![Allure Log](image/allure-report-log.png)

** Screenshot on Failure **

![Allure Screenshot on Fail](image/allure-report-screenshot-on-fail.png)


**testNG Report:**

Path: `root/test-output/index.html`

** TestNG Report Overview **

![TestNG Report](image/testNG-report.png)

### AUTHOR

- [@bichdao090202](https://www.github.com/bichdao090202)