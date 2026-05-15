package com.zigwheels.pages;

import java.time.Duration;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.StaleElementReferenceException;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import com.zigwheels.base.BasePage;

public class SearchPage extends BasePage {

	private WebDriverWait wait;

	private By searchResultItem = By.xpath("//li[contains(@class,'ui-menu-item')]");
	private By bikePrice  = By.xpath("//div[contains(@class,'bike_price')]/div");
	private By bikeRating = By.xpath("//span[contains(@class,'r-n')]");
	private By bikeName   = By.xpath("//div[contains(@class,'model-right')]//h1");

	public SearchPage(WebDriver driver) {
		super(driver);
		this.wait = new WebDriverWait(driver, Duration.ofSeconds(10));
	}

	public void selectBikeFromResults(String bikeName) {
		wait.until(ExpectedConditions.presenceOfAllElementsLocatedBy(searchResultItem));
		List<WebElement> results = driver.findElements(searchResultItem);
		for (WebElement result : results) {
			try {
				if (result.getText().toLowerCase().contains(bikeName.toLowerCase())) {
					wait.until(ExpectedConditions.elementToBeClickable(result)).click();
					return;
				}
			} catch (StaleElementReferenceException e) {
				results = driver.findElements(searchResultItem);
			}
		}
		// Fallback: click first result if no exact match found
		if (!results.isEmpty()) {
			results.get(0).click();
		}
	}

	public String getBikePrice() {
		WebElement priceElement = wait.until(ExpectedConditions.visibilityOfElementLocated(bikePrice));
		String price = priceElement.getText();
		return price != null ? price.trim() : "";
	}

	public String getBikeRating() {
		WebElement ratingElement = wait.until(ExpectedConditions.visibilityOfElementLocated(bikeRating));
		return ratingElement.getText().trim();
	}

	public void printBikeDetails() {
		String name   = wait.until(ExpectedConditions.visibilityOfElementLocated(bikeName)).getText().trim();
		String price  = getBikePrice();
		String rating = getBikeRating();

		System.out.println("=== Bike Details ===");
		System.out.println("Name   : " + name);
		System.out.println("Price  : " + price);
		System.out.println("Rating : " + rating);
	}
}
