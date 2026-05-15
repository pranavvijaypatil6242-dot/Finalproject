package tests;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

import com.zigwheels.pages.HomePage;
import com.zigwheels.pages.LoginPage;
import com.zigwheels.utils.ScreenShotUtil;

import base.BaseTest;

public class InvalidLoginTest extends BaseTest {

    String parentWindow;

    @BeforeClass
    public void initPages() {
        homePage = new HomePage(driver);
        loginPage = new LoginPage(driver);
    }

    @Test
    public void verifyHomePage() {
        String title = driver.getTitle();
        Assert.assertTrue(title.toLowerCase().contains("zigwheels"), "Home page title mismatch");
    }

    @Test(dependsOnMethods = "verifyHomePage")
    public void verifyLoginPopup() {
        homePage.goToLogin();
        wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//span[text()='Google']")));
    }

    @Test(dependsOnMethods = "verifyLoginPopup")
    public void verifyGoogleWindowOpens() {
        loginPage.clickOnGoogleLogin();
        parentWindow = loginPage.switchToGoogleWindow();
        String currentUrl = driver.getCurrentUrl();
        Assert.assertTrue(
            currentUrl.contains("google.com") || currentUrl.contains("accounts"),
            "Google login window did not open. Current URL: " + currentUrl
        );
    }

    @Test(dependsOnMethods = "verifyGoogleWindowOpens")
    public void verifyInvalidEmailError() {
        loginPage.enterInvalidEmail("thisdoesnotexist_xyz_12345@invalidomain.xyz");
        loginPage.clickNext();
        String error = loginPage.getErrorMessage();
        Assert.assertFalse(error.isEmpty(), "No error message displayed for invalid email");
    }

    @Test(dependsOnMethods = "verifyInvalidEmailError")
    public void captureErrorMessage() {
        String error = loginPage.getErrorMessage();
        System.out.println("=== Google Login Error Message ===");
        System.out.println(error);
        Assert.assertNotNull(error, "Error message is null");
        ScreenShotUtil.captureScreenshot(driver, "InvalidLoginTest_GoogleError");
    }
}
