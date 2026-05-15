package tests;

import java.util.List;

import org.openqa.selenium.support.ui.ExpectedConditions;
import org.testng.Assert;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

import com.zigwheels.pages.HomePage;
import com.zigwheels.pages.UsedCarsPage;
import com.zigwheels.utils.ScreenShotUtil;

import base.BaseTest;

public class UsedCarsTest extends BaseTest {

	@BeforeClass
	public void initPages() {
		homePage = new HomePage(driver);
		usedCarsPage = new UsedCarsPage(driver);
	}

	@Test
	public void verifyHomePage() {
		String title = driver.getTitle();
		Assert.assertTrue(title.toLowerCase().contains("zigwheels"), "Home page title mismatch");
	}

	@Test(dependsOnMethods = "verifyHomePage")
	public void verifyUsedCarsPage() {
		homePage.goToUsedCars();
		wait.until(ExpectedConditions.urlContains("used-car"));
		String url = driver.getCurrentUrl();
		Assert.assertTrue(url.contains("used-car"), "Not on Used Cars page");
	}

	@Test(dependsOnMethods = "verifyUsedCarsPage")
	public void verifyChennaiSelected() {
		usedCarsPage.selectChennai();
		wait.until(ExpectedConditions.urlContains("Chennai"));
		String url = driver.getCurrentUrl();
		Assert.assertTrue(url.toLowerCase().contains("chennai"), "Chennai not selected");
	}

	@Test(dependsOnMethods = "verifyChennaiSelected")
	public void verifyPopularModelsExist() {
		List<String> models = usedCarsPage.findPopularUsedCars();
		Assert.assertTrue(models.size() > 0, "No popular models found in Chennai");
	}

	@Test(dependsOnMethods = "verifyPopularModelsExist")
	public void displayPopularModels() {
		List<String> models = usedCarsPage.findPopularUsedCars();
		usedCarsPage.printPopularModels(models);
		Assert.assertFalse(models.isEmpty(), "Models list is empty");
		ScreenShotUtil.captureScreenshot(driver, "UsedCarsTest_Chennai_PopularModels");
	}
}
