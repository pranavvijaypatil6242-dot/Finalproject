package base;

import java.time.Duration;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.ITestContext;
import org.testng.annotations.*;

import com.zigwheels.pages.HomePage;
import com.zigwheels.pages.LoginPage;
import com.zigwheels.pages.SearchPage;
import com.zigwheels.pages.UpcomingBikesPage;
import com.zigwheels.pages.UsedCarsPage;
import com.zigwheels.utils.ConfigReader;

public class BaseTest {
    protected WebDriver driver;
    protected WebDriverWait wait;
    protected HomePage homePage;
    protected UsedCarsPage usedCarsPage;
    protected LoginPage loginPage;
    protected UpcomingBikesPage upcomingBikesPage;
    protected SearchPage searchBikePage;

    @BeforeClass
    public void setUp(ITestContext context) {
        ChromeOptions options = new ChromeOptions();
        options.addArguments("--disable-notifications");
        options.addArguments("--disable-popup-blocking");
        // Hide Selenium automation flags so Google OAuth popup is not blocked
        options.addArguments("--disable-blink-features=AutomationControlled");
        options.setExperimentalOption("excludeSwitches", new String[]{"enable-automation"});
        options.setExperimentalOption("useAutomationExtension", false);
        driver = new ChromeDriver(options);
        // Hide webdriver property from JavaScript detection
        ((org.openqa.selenium.JavascriptExecutor) driver)
            .executeScript("Object.defineProperty(navigator, 'webdriver', {get: () => undefined})");
        wait = new WebDriverWait(driver, Duration.ofSeconds(15));
        driver.manage().window().maximize();
        driver.get(ConfigReader.getProperty("baseUrl"));

        // Make driver available to listener
        context.setAttribute("driver", driver);
    }


    @AfterClass
    public void tearDown() {
        if (driver != null) {
            driver.quit();
        }
    }
}
