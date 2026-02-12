package com.sdet.selenium.tests;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;
import com.sdet.selenium.utilities.BrowserUtils;

/**
 * Test Case 1: Firefox - MakeMyTrip Logo Verification
 * Launch Make My Trip website in Firefox and verify logo is present
 */
public class MakeMyTripFirefoxTest {
    
    private WebDriver driver;
    private final String MAKEMYTRIP_URL = "https://www.makemytrip.com/";
    
    /**
     * Setup method - executed before each test
     * Initialize Firefox driver and navigate to URL
     */
    @BeforeMethod
    public void setUp() {
        System.out.println("\n========================================");
        System.out.println("FIREFOX TEST - TEST SETUP STARTED");
        System.out.println("========================================");
        
        // Initialize Firefox driver
        driver = BrowserUtils.initFirefoxDriver();
        System.out.println("Firefox Driver initialized successfully");
        
        // Navigate to MakeMyTrip URL
        BrowserUtils.navigateToURL(driver, MAKEMYTRIP_URL);
        System.out.println("Navigated to: " + MAKEMYTRIP_URL);
        
        // Wait for page to load
        BrowserUtils.waitForPageLoad(driver, 15);
        System.out.println("Page loaded successfully\n");
    }
    
    /**
     * Test Case: Verify Make My Trip Logo is Present
     * XPath for logo: //img[@class='logo_makemytrip']
     */
    @Test(description = "Verify MakeMyTrip logo is present on the page")
    public void testMakeMyTripLogoPresence() {
        System.out.println("TEST EXECUTED: Verify MakeMyTrip Logo Presence");
        System.out.println("============================================");
        
        try {
            // XPath for MakeMyTrip logo
            String logoXPath = "//img[@class='logo_makemytrip']";
            
            System.out.println("Looking for logo using XPath: " + logoXPath);
            
            // Check if logo is present
            boolean isLogoPresent = BrowserUtils.isElementPresentByXPath(driver, logoXPath);
            
            if (isLogoPresent) {
                System.out.println("✓ MakeMyTrip LOGO FOUND on the page");
                System.out.println("✓ TEST PASSED: Logo verification successful");
                assert true;
            } else {
                System.out.println("✗ MakeMyTrip LOGO NOT FOUND on the page");
                System.out.println("✗ TEST FAILED: Logo verification failed");
                assert false : "Logo not found on page";
            }
            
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
        System.out.println("FIREFOX TEST - TEST TEARDOWN STARTED");
        System.out.println("========================================");
        
        // Close the browser
        BrowserUtils.closeBrowser(driver);
        System.out.println("Firefox Driver closed successfully");
        System.out.println("========================================\n");
    }
}
