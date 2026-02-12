package com.sdet.selenium.utilities;

import io.github.bonigarcia.wdm.WebDriverManager;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.openqa.selenium.support.ui.ExpectedConditions;
import java.time.Duration;

/**
 * Generic Browser Utilities Class
 * Provides reusable methods for browser interactions
 */
public class BrowserUtils {

    /**
     * Initialize Chrome Driver with WebDriverManager
     * @return WebDriver instance
     */
    public static WebDriver initChromeDriver() {
        WebDriverManager.chromedriver().setup();
        WebDriver driver = new org.openqa.selenium.chrome.ChromeDriver();
        driver.manage().window().maximize();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
        return driver;
    }

    /**
     * Initialize Firefox Driver with WebDriverManager
     * @return WebDriver instance
     */
    public static WebDriver initFirefoxDriver() {
        WebDriverManager.firefoxdriver().setup();
        WebDriver driver = new org.openqa.selenium.firefox.FirefoxDriver();
        driver.manage().window().maximize();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
        return driver;
    }

    /**
     * Wait for element to be visible
     * @param driver WebDriver instance
     * @param by By locator
     * @param timeoutSeconds Timeout in seconds
     * @return WebElement
     */
    public static WebElement waitForElement(WebDriver driver, By by, int timeoutSeconds) {
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(timeoutSeconds));
        return wait.until(ExpectedConditions.visibilityOfElementLocated(by));
    }

    /**
     * Wait for element to be clickable
     * @param driver WebDriver instance
     * @param by By locator
     * @param timeoutSeconds Timeout in seconds
     * @return WebElement
     */
    public static WebElement waitForClickableElement(WebDriver driver, By by, int timeoutSeconds) {
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(timeoutSeconds));
        return wait.until(ExpectedConditions.elementToBeClickable(by));
    }

    /**
     * Click on element
     * @param driver WebDriver instance
     * @param by By locator
     */
    public static void clickElement(WebDriver driver, By by) {
        WebElement element = driver.findElement(by);
        element.click();
    }

    /**
     * Click on element using XPath
     * @param driver WebDriver instance
     * @param xpath XPath expression
     */
    public static void clickElementByXPath(WebDriver driver, String xpath) {
        WebElement element = driver.findElement(By.xpath(xpath));
        element.click();
    }

    /**
     * Type text into element
     * @param driver WebDriver instance
     * @param by By locator
     * @param text Text to type
     */
    public static void typeText(WebDriver driver, By by, String text) {
        WebElement element = driver.findElement(by);
        element.clear();
        element.sendKeys(text);
    }

    /**
     * Type text into element using XPath
     * @param driver WebDriver instance
     * @param xpath XPath expression
     * @param text Text to type
     */
    public static void typeTextByXPath(WebDriver driver, String xpath, String text) {
        WebElement element = driver.findElement(By.xpath(xpath));
        element.clear();
        element.sendKeys(text);
    }

    /**
     * Get text from element
     * @param driver WebDriver instance
     * @param by By locator
     * @return Text content of element
     */
    public static String getText(WebDriver driver, By by) {
        return driver.findElement(by).getText();
    }

    /**
     * Get text from element using XPath
     * @param driver WebDriver instance
     * @param xpath XPath expression
     * @return Text content of element
     */
    public static String getTextByXPath(WebDriver driver, String xpath) {
        return driver.findElement(By.xpath(xpath)).getText();
    }

    /**
     * Check if element is present
     * @param driver WebDriver instance
     * @param by By locator
     * @return true if element is present, false otherwise
     */
    public static boolean isElementPresent(WebDriver driver, By by) {
        try {
            driver.findElement(by);
            return true;
        } catch (org.openqa.selenium.NoSuchElementException e) {
            return false;
        }
    }

    /**
     * Check if element is present using XPath
     * @param driver WebDriver instance
     * @param xpath XPath expression
     * @return true if element is present, false otherwise
     */
    public static boolean isElementPresentByXPath(WebDriver driver, String xpath) {
        try {
            driver.findElement(By.xpath(xpath));
            return true;
        } catch (org.openqa.selenium.NoSuchElementException e) {
            return false;
        }
    }

    /**
     * Select value from dropdown using visible text
     * @param driver WebDriver instance
     * @param by By locator
     * @param visibleText Text to select
     */
    public static void selectDropdownByVisibleText(WebDriver driver, By by, String visibleText) {
        Select select = new Select(driver.findElement(by));
        select.selectByVisibleText(visibleText);
    }

    /**
     * Select value from dropdown using value attribute
     * @param driver WebDriver instance
     * @param by By locator
     * @param value Value attribute to select
     */
    public static void selectDropdownByValue(WebDriver driver, By by, String value) {
        Select select = new Select(driver.findElement(by));
        select.selectByValue(value);
    }

    /**
     * Close the browser
     * @param driver WebDriver instance
     */
    public static void closeBrowser(WebDriver driver) {
        if (driver != null) {
            driver.quit();
        }
    }

    /**
     * Navigate to URL
     * @param driver WebDriver instance
     * @param url URL to navigate to
     */
    public static void navigateToURL(WebDriver driver, String url) {
        driver.navigate().to(url);
    }

    /**
     * Take a screenshot
     * @param driver WebDriver instance
     * @param fileName File name for screenshot
     */
    public static void takeScreenshot(WebDriver driver, String fileName) {
        try {
            org.openqa.selenium.TakesScreenshot screenshot = (org.openqa.selenium.TakesScreenshot) driver;
            java.io.File sourceFile = screenshot.getScreenshotAs(org.openqa.selenium.OutputType.FILE);
            java.io.File destFile = new java.io.File("screenshots/" + fileName + ".png");
            org.apache.commons.io.FileUtils.copyFile(sourceFile, destFile);
            System.out.println("Screenshot saved: " + destFile.getAbsolutePath());
        } catch (Exception e) {
            System.out.println("Failed to take screenshot: " + e.getMessage());
        }
    }

    /**
     * Wait for page to load
     * @param driver WebDriver instance
     * @param timeoutSeconds Timeout in seconds
     */
    public static void waitForPageLoad(WebDriver driver, int timeoutSeconds) {
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(timeoutSeconds));
        wait.until(webDriver -> ((org.openqa.selenium.JavascriptExecutor) webDriver)
                .executeScript("return document.readyState").equals("complete"));
    }
}
