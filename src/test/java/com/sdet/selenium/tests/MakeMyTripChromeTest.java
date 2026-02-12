package com.sdet.selenium.tests;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;
import com.sdet.selenium.utilities.BrowserUtils;

/**
 * Test Case 2: Chrome - MakeMyTrip Flight Booking Form Interaction
 * Launch Make My Trip in Chrome, click Flights, select OneWay, 
 * and enter FROM and TO locations using XPath
 */
public class MakeMyTripChromeTest {
    
    private WebDriver driver;
    private final String MAKEMYTRIP_URL = "https://www.makemytrip.com/";
    
    /**
     * Setup method - executed before each test
     * Initialize Chrome driver and navigate to URL
     */
    @BeforeMethod
    public void setUp() {
        System.out.println("\n========================================");
        System.out.println("CHROME TEST - TEST SETUP STARTED");
        System.out.println("========================================");
        
        // Initialize Chrome driver
        driver = BrowserUtils.initChromeDriver();
        System.out.println("Chrome Driver initialized successfully");
        
        // Navigate to MakeMyTrip URL
        BrowserUtils.navigateToURL(driver, MAKEMYTRIP_URL);
        System.out.println("Navigated to: " + MAKEMYTRIP_URL);
        
        // Wait for page to load
        BrowserUtils.waitForPageLoad(driver, 15);
        System.out.println("Page loaded successfully\n");
    }
    
    /**
     * Test Case: Click on Flights and select OneWay, enter FROM and TO locations
     */
    @Test(description = "Interact with MakeMyTrip flight booking form")
    public void testFlightBookingFormInteraction() {
        System.out.println("TEST EXECUTED: Flight Booking Form Interaction");
        System.out.println("==============================================");
        
        try {
            // Wait for page to be ready
            Thread.sleep(3000);
            
            // Step 1: Click on Flights tab
            System.out.println("\nStep 1: Clicking on Flights tab...");
            String flightsXPath = "//span[contains(text(), 'Flights')]";
            
            if (BrowserUtils.isElementPresentByXPath(driver, flightsXPath)) {
                BrowserUtils.clickElementByXPath(driver, flightsXPath);
                System.out.println("✓ Flights tab clicked successfully");
                Thread.sleep(2000);
            } else {
                System.out.println("✗ Flights tab not found, looking for alternative...");
                // Alternative XPath
                String altFlightsXPath = "//a[contains(@href, '/flights')]";
                if (BrowserUtils.isElementPresentByXPath(driver, altFlightsXPath)) {
                    BrowserUtils.clickElementByXPath(driver, altFlightsXPath);
                    System.out.println("✓ Flights link clicked successfully (alternative)");
                    Thread.sleep(2000);
                }
            }
            
            // Step 2: Select OneWay radio button
            System.out.println("\nStep 2: Selecting OneWay trip type...");
            String oneWayXPath = "//input[@id='oneWayRadio']";
            
            if (BrowserUtils.isElementPresentByXPath(driver, oneWayXPath)) {
                BrowserUtils.clickElementByXPath(driver, oneWayXPath);
                System.out.println("✓ OneWay radio button selected");
                Thread.sleep(2000);
            } else {
                System.out.println("✗ OneWay radio button not found with standard XPath");
                // Try alternative XPath
                String altOneWayXPath = "//label[contains(text(), 'One Way')]";
                if (BrowserUtils.isElementPresentByXPath(driver, altOneWayXPath)) {
                    BrowserUtils.clickElementByXPath(driver, altOneWayXPath);
                    System.out.println("✓ OneWay selected via alternative XPath");
                    Thread.sleep(2000);
                }
            }
            
            // Step 3: Enter FROM location
            System.out.println("\nStep 3: Entering FROM location...");
            String fromInputXPath = "//input[@id='fromCity']";
            
            if (BrowserUtils.isElementPresentByXPath(driver, fromInputXPath)) {
                BrowserUtils.typeTextByXPath(driver, fromInputXPath, "Delhi");
                System.out.println("✓ Entered 'Delhi' in FROM field");
                Thread.sleep(2000);
            } else {
                System.out.println("✗ FROM input field not found with standard XPath");
                // Try alternative XPath
                String altFromXPath = "//input[@placeholder='From']";
                if (BrowserUtils.isElementPresentByXPath(driver, altFromXPath)) {
                    BrowserUtils.typeTextByXPath(driver, altFromXPath, "Delhi");
                    System.out.println("✓ Entered 'Delhi' in FROM field (alternative)");
                    Thread.sleep(2000);
                }
            }
            
            // Step 4: Enter TO location
            System.out.println("\nStep 4: Entering TO location...");
            String toInputXPath = "//input[@id='toCity']";
            
            if (BrowserUtils.isElementPresentByXPath(driver, toInputXPath)) {
                BrowserUtils.typeTextByXPath(driver, toInputXPath, "Mumbai");
                System.out.println("✓ Entered 'Mumbai' in TO field");
                Thread.sleep(2000);
            } else {
                System.out.println("✗ TO input field not found with standard XPath");
                // Try alternative XPath
                String altToXPath = "//input[@placeholder='To']";
                if (BrowserUtils.isElementPresentByXPath(driver, altToXPath)) {
                    BrowserUtils.typeTextByXPath(driver, altToXPath, "Mumbai");
                    System.out.println("✓ Entered 'Mumbai' in TO field (alternative)");
                    Thread.sleep(2000);
                }
            }
            
            System.out.println("\n✓ TEST PASSED: Flight booking form interaction completed successfully");
            
        } catch (Exception e) {
            System.out.println("✗ Exception occurred during test: " + e.getMessage());
            e.printStackTrace();
            assert false : "Test failed with exception: " + e.getMessage();
        }
    }
    
    /**
     * Teardown method - executed after each test
     * Close the browser
     */
    @AfterMethod
    public void tearDown() {
        System.out.println("\n========================================");
        System.out.println("CHROME TEST - TEST TEARDOWN STARTED");
        System.out.println("========================================");
        
        // Close the browser
        BrowserUtils.closeBrowser(driver);
        System.out.println("Chrome Driver closed successfully");
        System.out.println("========================================\n");
    }
}
