package tests;

import org.testng.Assert;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

import com.zigwheels.pages.HomePage;
import com.zigwheels.pages.SearchPage;
import com.zigwheels.utils.ScreenShotUtil;

import base.BaseTest;

public class SearchBikeTest extends BaseTest {

	public String BIKE_NAME = "Bajaj Platina";

	@BeforeClass
	public void initPages() {
		homePage = new HomePage(driver);
		searchBikePage = new SearchPage(driver);
	}

	@Test
	public void verifyHomePage() {
		String title = driver.getTitle();
		Assert.assertTrue(title.toLowerCase().contains("zigwheels"), "Home page title mismatch");
	}

	//remember
	@Test(dependsOnMethods = "verifyHomePage")
	public void verifySearchResults() {
		homePage.search(BIKE_NAME);
		searchBikePage.selectBikeFromResults(BIKE_NAME);
		String title = driver.getTitle();
		Assert.assertTrue(title.toLowerCase().contains(BIKE_NAME.toLowerCase()), "Search results page not loaded");
	}

	@Test(dependsOnMethods = "verifySearchResults")
	public void verifyBikeDetailsPage() {
		String url = driver.getCurrentUrl();
		Assert.assertFalse(url.isEmpty(), "Bike details page not loaded");
	}

	@Test(dependsOnMethods = "verifyBikeDetailsPage")
	public void verifyBikePrice() {
		String price = searchBikePage.getBikePrice();
		Assert.assertFalse(price.isEmpty(), "Bike price is empty");
	}

	@Test(dependsOnMethods = "verifyBikePrice")
	public void displayBikeDetails() {
		searchBikePage.printBikeDetails();
		String rating = searchBikePage.getBikeRating();
		Assert.assertFalse(rating.isEmpty(), "Bike rating is empty");
		ScreenShotUtil.captureScreenshot(driver, "SearchBikeTest_BajajPlatina_Details");
	}
}
