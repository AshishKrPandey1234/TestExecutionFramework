package org.example.testexecutionframework;

import org.example.testexecutionframework.entity.TestCase;
import org.openqa.selenium.By;
import org.openqa.selenium.TimeoutException;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class BlazeDemoTestManager {

    // This is the main method called from TestExecutionService
    public static String runTest(TestCase testCase) {
        // You can add logic here to choose which method to run
        switch (testCase.getName()) {
            case "TC-301.1 Verify home page loads":
                return verifyHomePageLoads(testCase.getUrl());
            case "TC-302.1 Search flights Boston -> London":
                return searchFlights(testCase.getUrl(), "Boston", "London");
            case "TC-302.2 Search flights New York -> Paris":
                return searchFlights(testCase.getUrl(), "New York", "Paris");
            case "TC-304.1 Complete booking":
            case "TC-305.1 End-to-end booking flow":
                return completeBooking(testCase.getUrl());
            // You would add more cases for each of your other UI tests here
            default:
                return "FAILED: UI Test case not implemented.";
        }
    }

    // --- Individual Test Methods ---

    public static String verifyHomePageLoads(String url) {
        WebDriver driver = null;
        try {
            driver = new ChromeDriver();
            driver.get(url);
            if (driver.getTitle().contains("BlazeDemo")) {
                return "PASSED";
            }
            return "FAILED";
        } catch (Exception e) {
            return "FAILED: " + e.getMessage();
        } finally {
            if (driver != null) {
                driver.quit();
            }
        }
    }

    public static String searchFlights(String url, String from, String to) {
        WebDriver driver = null;
        try {
            driver = new ChromeDriver();
            WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(15));
            driver.get(url);

            WebElement fromPortSelect = wait.until(ExpectedConditions.presenceOfElementLocated(By.name("fromPort")));
            new Select(fromPortSelect).selectByValue(from);

            WebElement toPortSelect = wait.until(ExpectedConditions.presenceOfElementLocated(By.name("toPort")));
            new Select(toPortSelect).selectByValue(to);

            wait.until(ExpectedConditions.elementToBeClickable(By.cssSelector("input[type='submit']"))).click();

            wait.until(ExpectedConditions.presenceOfElementLocated(By.tagName("table")));
            return "PASSED";
        } catch (Exception e) {
            return "FAILED: " + e.getMessage();
        } finally {
            if (driver != null) {
                driver.quit();
            }
        }
    }

    public static String completeBooking(String url) {
        WebDriver driver = null;
        try {
            // This logic is complex as it requires navigating through pages.
            // For a complete flow, we will start from the homepage.
            driver = new ChromeDriver();
            WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(15));
            driver.get("https://blazedemo.com/");

            // 1. Search for flights (pre-requisite)
            WebElement fromPortSelect = wait.until(ExpectedConditions.presenceOfElementLocated(By.name("fromPort")));
            new Select(fromPortSelect).selectByValue("Boston");
            WebElement toPortSelect = wait.until(ExpectedConditions.presenceOfElementLocated(By.name("toPort")));
            new Select(toPortSelect).selectByValue("London");
            wait.until(ExpectedConditions.elementToBeClickable(By.cssSelector("input[type='submit']"))).click();

            // 2. Select a flight
            wait.until(ExpectedConditions.presenceOfElementLocated(By.tagName("table")));
            wait.until(ExpectedConditions.elementToBeClickable(By.cssSelector("input[type='submit']"))).click();

            // 3. Fill passenger details
            WebElement nameField = wait.until(ExpectedConditions.presenceOfElementLocated(By.id("name")));
            nameField.sendKeys("Ashish Pandey");
            driver.findElement(By.id("address")).sendKeys("123 Test Street");
            driver.findElement(By.id("city")).sendKeys("Test City");
            driver.findElement(By.id("state")).sendKeys("Test State");
            driver.findElement(By.id("zipCode")).sendKeys("12345");

            // 4. Click Purchase Flight button
            wait.until(ExpectedConditions.elementToBeClickable(By.cssSelector("input[value='Purchase Flight']"))).click();

            // 5. Verify confirmation
            WebElement confirmationMessage = wait.until(ExpectedConditions.presenceOfElementLocated(By.tagName("h1")));
            if (confirmationMessage.getText().contains("Thank you for your purchase")) {
                return "PASSED";
            } else {
                return "FAILED: Confirmation message not found.";
            }

        } catch (Exception e) {
            return "FAILED: " + e.getMessage();
        } finally {
            if (driver != null) {
                driver.quit();
            }
        }
    }
}