package org.example.testexecutionframework.tests.ui;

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

public class BlazeDemoTest {

    public static String runTest(String url) {
        WebDriver driver = null;
        try {
            ChromeOptions options = new ChromeOptions();
            // options.addArguments("--headless"); // Keep this commented to see browsers
            options.addArguments("--disable-gpu");
            options.addArguments("--window-size=1920,1080");

            driver = new ChromeDriver(options);
            WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(15));

            driver.get(url);
            System.out.println("Navigated to: " + driver.getTitle());

            // 1. Find and select departure and destination cities
            WebElement fromPortSelect = wait.until(ExpectedConditions.presenceOfElementLocated(By.name("fromPort")));
            new Select(fromPortSelect).selectByValue("Boston");
            System.out.println("Selected departure city.");

            WebElement toPortSelect = wait.until(ExpectedConditions.presenceOfElementLocated(By.name("toPort")));
            new Select(toPortSelect).selectByValue("London");
            System.out.println("Selected destination city.");

            // 2. Click find flights
            wait.until(ExpectedConditions.elementToBeClickable(By.cssSelector("input[type='submit']"))).click();
            System.out.println("Clicked Find Flights button.");

            // 3. Verify results page by checking for the flight table
            // This is the CORRECTED line. It waits for the flight table to appear.
            wait.until(ExpectedConditions.presenceOfElementLocated(By.tagName("table")));
            System.out.println("Verified results page. Flight table is present.");

            // 4. Choose a flight
            wait.until(ExpectedConditions.elementToBeClickable(By.cssSelector("input[type='submit']"))).click();
            System.out.println("Selected a flight.");

            // 5. Fill passenger details and complete purchase
            WebElement nameField = wait.until(ExpectedConditions.presenceOfElementLocated(By.id("name")));
            nameField.sendKeys("Ashish Pandey");

            WebElement addressField = driver.findElement(By.id("address"));
            addressField.sendKeys("123 Test Street");

            WebElement cityField = driver.findElement(By.id("city"));
            cityField.sendKeys("Test City");

            WebElement stateField = driver.findElement(By.id("state"));
            stateField.sendKeys("Test State");

            WebElement zipCodeField = driver.findElement(By.id("zipCode"));
            zipCodeField.sendKeys("12345");
            System.out.println("Filled passenger details.");

            wait.until(ExpectedConditions.elementToBeClickable(By.cssSelector("input[value='Purchase Flight']"))).click();
            System.out.println("Clicked Purchase Flight button.");

            // 6. Verify confirmation message
            WebElement confirmationMessage = wait.until(ExpectedConditions.presenceOfElementLocated(By.tagName("h1")));
            if (confirmationMessage.getText().contains("Thank you for your purchase")) {
                System.out.println("Confirmation message verified. Test passed.");
                return "PASSED";
            } else {
                return "FAILED: Confirmation message not found.";
            }

        } catch (Exception e) {
            e.printStackTrace();
            if (e instanceof TimeoutException) {
                return "FAILED: Element not found after 15 seconds. The web page may have changed.";
            }
            return "FAILED: An unexpected error occurred during the UI test: " + e.getMessage();
        } finally {
            if (driver != null) {
                driver.quit();
            }
        }
    }
}