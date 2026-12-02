# SauceDemo QA Automation

Java + Selenium + TestNG automation for https://www.saucedemo.com

## Requirements
- Java 17+
- Maven
- Google Chrome (ChromeDriver is downloaded automatically by Selenium Manager)

## Run
```bash
mvn test                    # with browser window
mvn test -Dheadless=true    # headless
```

## Structure
```
src/test/java/com/saucedemo/
├── base/BaseTest.java        # browser setup (@BeforeMethod) / teardown (@AfterMethod)
├── pages/                    # Page Objects
│   ├── LoginPage.java
│   └── InventoryPage.java
└── tests/
    └── LoginTest.java        # valid login, wrong password, locked-out user
```

## Status
- [x] Task 2 – infrastructure & login tests
- [ ] Task 1 – STD
- [ ] Task 3 – sorting
- [ ] Task 4 – end-to-end purchase
- [ ] Task 5 – code review (ReviewedTest.java + REPORT_AI.md)
