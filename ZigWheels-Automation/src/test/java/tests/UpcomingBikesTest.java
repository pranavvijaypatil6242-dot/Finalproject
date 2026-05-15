package tests;

import org.testng.Assert;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

import com.zigwheels.pages.HomePage;
import com.zigwheels.pages.UpcomingBikesPage;
import com.zigwheels.utils.ScreenShotUtil;

import base.BaseTest;

public class UpcomingBikesTest extends BaseTest {

	@BeforeClass
	public void initPages() {
		homePage = new HomePage(driver);
		upcomingBikesPage = new UpcomingBikesPage(driver);
	}

	@Test
	public void verifyHomePage() {
		String title = driver.getTitle();
		Assert.assertTrue(title.toLowerCase().contains("zigwheels"), "Home page title mismatch");
	}

	@Test(dependsOnMethods = "verifyHomePage")
	public void verifyUpcomingBikesPage() {
		homePage.goToUpcomingBikes();
		String url = driver.getCurrentUrl();
		Assert.assertTrue(url.contains("upcoming-bikes"), "Not on Upcoming Bikes page");
	}

	@Test(dependsOnMethods = "verifyUpcomingBikesPage")
	public void verifyIfFilterApplied() {
		upcomingBikesPage.selectHonda();
		String url = driver.getCurrentUrl();
		Assert.assertTrue(url.toLowerCase().contains("honda"), "Honda filter not applied");
	}

	@Test(dependsOnMethods = "verifyIfFilterApplied")
	public void checkIfBikesUnderFourLakhExist() {
		int count = upcomingBikesPage.findBikesUnder4Lakhs();
		Assert.assertTrue(count > 0, "No Honda bikes found under 4 Lac");
	}

	@Test(dependsOnMethods = "checkIfBikesUnderFourLakhExist")
	public void bikesUnder4Lakh() {
		int count = upcomingBikesPage.findBikesUnder4Lakhs();
		Assert.assertTrue(count > 0, "No bikes to display");
		ScreenShotUtil.captureScreenshot(driver, "UpcomingBikesTest_Honda_Under4Lakh");
	}
}
