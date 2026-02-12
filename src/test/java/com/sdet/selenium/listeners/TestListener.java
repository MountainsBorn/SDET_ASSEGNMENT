package com.sdet.selenium.listeners;

import org.testng.ITestContext;
import org.testng.ITestListener;
import org.testng.ITestResult;
import java.text.SimpleDateFormat;
import java.util.Date;

/**
 * TestNG Custom Listener for test execution reporting
 */
public class TestListener implements ITestListener {
    
    private int passedCount = 0;
    private int failedCount = 0;
    private int skippedCount = 0;
    private long startTime;
    private long endTime;
    
    @Override
    public void onStart(ITestContext context) {
        startTime = System.currentTimeMillis();
        System.out.println("\n" + "=".repeat(80));
        System.out.println("TEST SUITE STARTED: " + context.getName());
        System.out.println("Start Time: " + new SimpleDateFormat("yyyy-MM-dd HH:mm:ss").format(new Date()));
        System.out.println("=".repeat(80) + "\n");
    }
    
    @Override
    public void onTestStart(ITestResult result) {
        System.out.println("\n" + "-".repeat(80));
        System.out.println("TEST STARTED: " + result.getName());
        System.out.println("Description: " + (result.getMethod().getDescription() != null ? 
                          result.getMethod().getDescription() : "No description"));
        System.out.println("Class: " + result.getTestClass().getName());
        System.out.println("-".repeat(80));
    }
    
    @Override
    public void onTestSuccess(ITestResult result) {
        passedCount++;
        long duration = result.getEndMillis() - result.getStartMillis();
        System.out.println("\n✓ TEST PASSED: " + result.getName());
        System.out.println("Duration: " + duration + " ms");
    }
    
    @Override
    public void onTestFailure(ITestResult result) {
        failedCount++;
        long duration = result.getEndMillis() - result.getStartMillis();
        System.out.println("\n✗ TEST FAILED: " + result.getName());
        System.out.println("Duration: " + duration + " ms");
        System.out.println("Failure Cause: " + result.getThrowable());
    }
    
    @Override
    public void onTestSkipped(ITestResult result) {
        skippedCount++;
        System.out.println("\n⊘ TEST SKIPPED: " + result.getName());
    }
    
    @Override
    public void onFinish(ITestContext context) {
        endTime = System.currentTimeMillis();
        long totalDuration = endTime - startTime;
        
        System.out.println("\n" + "=".repeat(80));
        System.out.println("TEST SUITE FINISHED: " + context.getName());
        System.out.println("End Time: " + new SimpleDateFormat("yyyy-MM-dd HH:mm:ss").format(new Date()));
        System.out.println("\n" + "TEST RESULTS SUMMARY:");
        System.out.println("  Total Tests Run: " + context.getAllTestMethods().length);
        System.out.println("  ✓ Passed: " + passedCount);
        System.out.println("  ✗ Failed: " + failedCount);
        System.out.println("  ⊘ Skipped: " + skippedCount);
        System.out.println("  Total Duration: " + totalDuration + " ms (" + (totalDuration / 1000.0) + " seconds)");
        System.out.println("=".repeat(80) + "\n");
    }
}
