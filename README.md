# SDET Assignment - Complete Solution

## Project Overview
This project implements a complete SDET (Software Development Engineer in Test) assignment covering Java OOPs concepts, Python inheritance, Selenium automation testing with TestNG framework, and Maven project management.

## Project Structure

```
SDET_ASSIGNMENT/
├── src/
│   ├── main/
│   │   ├── java/com/sdet/oop/          # Java OOPs Classes
│   │   │   ├── Account.java             # Base class
│   │   │   ├── SavingsAccount.java      # Derived class
│   │   │   ├── CurrentAccount.java      # Derived class
│   │   │   └── AccountDemo.java         # Demo program
│   │   └── python/                      # Python Classes
│   │       ├── Student.py               # Student class
│   │       └── School.py                # School class (inherits from Student)
│   ├── test/
│   │   ├── java/com/sdet/selenium/
│   │   │   ├── utilities/
│   │   │   │   └── BrowserUtils.java    # Generic browser utility functions
│   │   │   ├── tests/
│   │   │   │   ├── MakeMyTripFirefoxTest.java    # Firefox test
│   │   │   │   └── MakeMyTripChromeTest.java     # Chrome test
│   │   │   └── listeners/
│   │   │       └── TestListener.java    # Custom TestNG listener
│   │   └── resources/
│   │       └── testng.xml               # TestNG configuration
│   └── main/resources/                  # Configuration files
├── pom.xml                              # Maven configuration
└── README.md                            # This file
```

## Requirements Implemented

### 1. Java OOPs Concepts
- **Account (Base Class)**: Abstract class with interest calculation methods
  - Variables: balance, accountNumber, accountHolder, interestRate
  - Methods: calculateInterest(), addInterestToAccount(), withdraw(), deposit()
  
- **SavingsAccount (Derived Class)**: Extends Account with savings-specific features
  - Additional features: minimumBalance, monthlyWithdrawalLimit
  - Overridden methods: calculateInterest(), withdraw()
  
- **CurrentAccount (Derived Class)**: Extends Account with overdraft facility
  - Additional features: overdraftLimit, overdraftChargePercentage
  - Overridden methods: calculateInterest(), withdraw()

### 2. Python Inheritance
- **Student Class**: Base class with Name, Grade, and Age
  - Methods: __init__(), display(), getStudentInfo()
  
- **School Class**: Inherits from Student
  - Additional attributes: school_name, school_id
  - Methods: schoolStudentDisplay(), getSchoolStudentInfo()

### 3. Selenium Firefox Test (MakeMyTrip Logo Verification)
- Launches Firefox browser
- Navigates to https://www.makemytrip.com/
- Verifies MakeMyTrip logo presence using XPath
- Uses TestNG @BeforeMethod and @AfterMethod annotations
- Generates test reports

### 4. Selenium Chrome Test (Flight Booking Form)
- Launches Chrome browser
- Navigates to https://www.makemytrip.com/
- Clicks on Flights tab using XPath
- Selects OneWay trip type
- Enters FROM location (Delhi)
- Enters TO location (Mumbai)
- Uses generic utility functions for all interactions
- Generates test reports

### 5. TestNG Implementation
- @BeforeMethod: Browser initialization and navigation
- @AfterMethod: Browser cleanup
- @Test: Test methods with descriptions
- Custom TestListener for enhanced reporting
- testng.xml: Test suite configuration

### 6. Generic Browser Utility Functions
BrowserUtils class provides:
- `initChromeDriver()`: Initialize Chrome driver
- `initFirefoxDriver()`: Initialize Firefox driver
- `clickElement()/clickElementByXPath()`: Click elements
- `typeText()/typeTextByXPath()`: Input text
- `getText()/getTextByXPath()`: Get element text
- `isElementPresent()/isElementPresentByXPath()`: Check element presence
- `waitForElement()`: Wait for element visibility
- `waitForClickableElement()`: Wait for element to be clickable
- `selectDropdownByVisibleText()`: Select dropdown values
- `navigateToURL()`: Navigate to websites
- `closeBrowser()`: Cleanup browsers
- `takeScreenshot()`: Capture screenshots
- `waitForPageLoad()`: Wait for page load completion

## Technologies Used

### Java
- Selenium WebDriver 4.15.0
- TestNG 7.8.1
- WebDriverManager 5.6.3
- Log4j 2.20.0

### Python
- Standard library (no external dependencies)

### Build & Test
- Maven 3.x
- Java 11+
- Firefox Browser
- Chrome Browser

## How to Run

### Prerequisites
1. Java 11 or higher installed
2. Maven 3.x installed
3. Chrome browser installed
4. Firefox browser installed
5. Git installed

### Building the Project
```bash
cd SDET_ASSIGNMENT
mvn clean install
```

### Running Java OOPs Demo
```bash
mvn exec:java -Dexec.mainClass="com.sdet.oop.AccountDemo"
```

### Running Python Scripts
#### Student Class Demo:
```bash
python src/main/python/Student.py
```

#### School Class Demo:
```bash
python src/main/python/School.py
```

### Running Selenium Tests with TestNG

#### Run all tests:
```bash
mvn test
```

#### Run specific test:
```bash
mvn test -Dtest=MakeMyTripFirefoxTest
mvn test -Dtest=MakeMyTripChromeTest
```

#### Generate TestNG HTML Report:
```bash
mvn test -DsuiteXmlFile=src/test/resources/testng.xml
mvn surefire-report:report
```

The HTML report will be generated at: `target/site/surefire-report.html`

## Test Results

### Java OOPs Tests
- Account inheritance and polymorphism demonstrated
- Interest calculation with method overriding
- Withdraw and deposit operations with validation

### Python Tests
- Student class creation and display
- School inheritance from Student
- Multiple method implementations

### Selenium Tests
- Firefox test: Logo verification on MakeMyTrip
- Chrome test: Flight booking form interaction
- XPath-based element locators
- TestNG reporting and HTML reports generated

## Git Repository Details

**To create a GitHub repository and push code:**

```bash
# Initialize git repository
git init

# Add all files
git add .

# Initial commit
git commit -m "Initial commit: SDET assignment project"

# Create new branch
git checkout -b develop

# Add remote (replace with your GitHub URL)
git remote add origin https://github.com/yourusername/SDET_ASSIGNMENT.git

# Push to develop branch
git push -u origin develop
```

## Key Features

✓ Clean code organization with proper package structure
✓ Reusable utility functions for browser interactions
✓ Comprehensive error handling
✓ Detailed logging and reporting
✓ TestNG integration for professional test reporting
✓ Maven-based project management
✓ Supports multiple browsers (Firefox, Chrome)
✓ XPath-based element locators
✓ Wait mechanisms for reliable test execution

## Troubleshooting

### WebDriver Issues
- WebDriverManager automatically downloads the appropriate driver versions
- Ensure Chrome and Firefox browsers are installed

### XPath Issues
- If XPath selectors fail, alternative XPaths are provided in the test code
- Use browser Developer Tools (F12) to inspect and create custom XPaths

### Maven Issues
- Run `mvn clean` before rebuilding
- Check Java version: `java -version`
- Update Maven: `mvn -v`

## Contact & Details

For any issues or questions regarding the SDET assignment, please refer to the source code documentation within each class.

**Author**: SDET Automation Team
**Date**: February 2026
**Version**: 1.0
