package com.zigwheels.pages;

import java.time.Duration;
import java.util.Set;

import org.openqa.selenium.By;
import org.openqa.selenium.TimeoutException;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import com.zigwheels.base.BasePage;

public class LoginPage extends BasePage {

    private By googleLoginBtn = By.xpath("//span[text()='Google']");

    // Google page locators
    private By emailField = By.id("identifierId");
    private By nextBtn    = By.id("identifierNext");

    // Multiple fallback locators for Google error message (Google updates these frequently)
    private By[] errorLocators = {
        By.xpath("//div[@aria-live='assertive']"),
        By.xpath("//span[@jsname='YFLo4b']"),
        By.xpath("//div[contains(@class,'o6cuMc')]"),
        By.xpath("//div[@data-error-code]"),
        By.xpath("//*[contains(@class,'error-msg')]")
    };

    public LoginPage(WebDriver driver) {
        super(driver);
    }

    public void clickOnGoogleLogin() {
        // Must use real click, NOT jsclick — JS clicks have no user-gesture context
        // and the browser silently blocks the Google OAuth popup window
        WebElement btn = wait.until(ExpectedConditions.elementToBeClickable(googleLoginBtn));
        btn.click();
    }

    public String switchToGoogleWindow() {
        String parentWindow = driver.getWindowHandle();
        WebDriverWait longWait = new WebDriverWait(driver, Duration.ofSeconds(20));
        try {
            // Google opens OAuth in a new popup window
            longWait.until(ExpectedConditions.numberOfWindowsToBe(2));
            Set<String> handles = driver.getWindowHandles();
            for (String handle : handles) {
                if (!handle.equals(parentWindow)) {
                    driver.switchTo().window(handle);
                    break;
                }
            }
        } catch (TimeoutException e) {
            // No new window — Google redirected in the same tab
            // Wait for URL to leave ZigWheels (works for any redirect destination)
            longWait.until(ExpectedConditions.not(
                ExpectedConditions.urlContains("zigwheels.com")
            ));
        }
        return parentWindow;
    }

    public void enterInvalidEmail(String email) {
        WebElement emailInput = driver.findElement(emailField);
        sendKeys(emailInput, email);
    }

    public void clickNext() {
        WebElement next = driver.findElement(nextBtn);
        click(next);
    }

    public String getErrorMessage() {
        WebDriverWait longWait = new WebDriverWait(driver, Duration.ofSeconds(15));
        for (By locator : errorLocators) {
            try {
                WebElement el = longWait.until(ExpectedConditions.visibilityOfElementLocated(locator));
                String text = el.getText().trim();
                if (!text.isEmpty()) return text;
            } catch (Exception ignored) {
                // try next locator
            }
        }
        return "";
    }
}
