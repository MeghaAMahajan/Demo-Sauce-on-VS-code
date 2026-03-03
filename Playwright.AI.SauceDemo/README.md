# Playwright.AI.SauceDemo

Comprehensive Playwright automation testing framework for SauceDemo e-commerce application with CI/CD integration.

## 📋 Project Overview

This project contains automated test cases for the SauceDemo application using Playwright with Java and JUnit 5.

### Test Suites

- **Playwright Java Tests** (`playwright-java-tests/`)
  - 70+ comprehensive test cases covering:
    - Login page validation
    - Product listing and sorting
    - Shopping cart functionality
    - Checkout process
    - Error handling and edge cases
  - Test execution: Maven with Surefire
  - Test reporting: HTML reports with statistics

## 🚀 Features

✅ **Automated Testing**
- JUnit 5 framework with Playwright browser automation
- Cross-browser testing support
- Parallel test execution

✅ **CI/CD Pipeline**
- GitHub Actions workflow automation
- Automatic test execution on push/PR
- Test result reporting and artifacts

✅ **Test Reporting**
- Surefire HTML reports with:
  - Test counts (passed/failed/skipped)
  - Execution times
  - Error stack traces
- Screenshots on test failure
- Test execution videos

✅ **Quality Assurance**
- Comprehensive test coverage
- Console output logging
- Build status reporting

## 📁 Project Structure

```
.
├── .github/workflows/
│   └── ci.yml                    # GitHub Actions CI/CD workflow
├── playwright-java-tests/         # Main test suite
│   ├── pom.xml                   # Maven configuration
│   ├── src/test/java/            # Test case classes (TC001 - TC070)
│   └── target/                   # Test outputs (reports, screenshots, videos)
├── testcases.csv                 # Test case specifications
├── playwright.config.js          # Playwright configuration
└── README.md                      # This file
```

## 🛠️ Technologies Used

- **Automation Framework**: Playwright Java
- **Test Framework**: JUnit 5
- **Build Tool**: Maven 3.6+
- **Java Version**: 11+
- **CI/CD**: GitHub Actions

## 📊 Test Execution

### Run All Tests
```bash
cd playwright-java-tests
mvn clean test
```

### Run Specific Test Suite
```bash
cd playwright-java-tests
mvn test -Dtest=TC004_VerifySuccessfulLoginTest
```

### Generate Test Reports
```bash
cd playwright-java-tests
mvn surefire-report:report
```

View reports in: `target/site/surefire-report.html`

## 🔄 GitHub Actions Workflow

The CI/CD pipeline automatically:
1. Runs on every push to `main` branch
2. Executes all 70+ test cases
3. Generates Surefire HTML reports
4. Captures screenshots and videos
5. Publishes results to GitHub checks
6. Comments on PRs with test summary

### Artifacts Generated
- **surefire-html-report** — Complete test statistics dashboard
- **playwright-java-test-reports** — Detailed test reports (XML format)
- **playwright-java-screenshots** — Failure screenshots
- **playwright-java-videos** — Test execution videos

## 📈 Test Coverage

| Test Category | Count | Status |
|---|---|---|
| Login Tests | 12 | ✅ |
| Product Tests | 10 | ✅ |
| Sorting Tests | 6 | ✅ |
| Cart Tests | 15 | ✅ |
| Checkout Tests | 17 | ✅ |
| Smoke Tests | 1 | ✅ |
| **Total** | **70+** | **✅** |

## 🔗 Repository

**GitHub**: https://github.com/priyamore2018/Playwright.AI.SauceDemo

## 📝 Latest Updates

- ✅ CI/CD pipeline configured with GitHub Actions
- ✅ Surefire HTML report generation integrated
- ✅ Test result publishing to GitHub checks enabled
- ✅ Artifact uploads for reports, screenshots, and videos
- ✅ All 70+ test cases automated

## 👤 Author

**Priyanka**  
ITVedant - Automation Test Engineering

---

**Last Updated**: February 16, 2026  
**Status**: Final Playwright Java Tests Run Ready ✅
