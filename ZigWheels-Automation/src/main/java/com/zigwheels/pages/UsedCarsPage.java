package com.zigwheels.pages;

import java.util.ArrayList;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;

import com.zigwheels.base.BasePage;

public class UsedCarsPage extends BasePage {

	public UsedCarsPage(WebDriver driver) {
		super(driver);
	}

	public void selectChennai() {
		wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("city-popup")));
		WebElement chennaiOption = driver.findElement(By.xpath("//*[@id='popularCityList']/li[7]/a"));
		chennaiOption.click();
	}

	public List<String> findPopularUsedCars() {
		
		wait.until(ExpectedConditions.visibilityOfAllElementsLocatedBy(By.xpath("//ul[contains(@class,'popularModels')]//label")));
		
		List<WebElement> modelElements = driver.findElements(By.xpath("//ul[contains(@class,'popularModels')]//label"));

		

		// Extract model names into a List
		List<String> popularModels = new ArrayList<>();
		for (WebElement model : modelElements) {
			String name = model.getText().trim();
			if (!name.isEmpty()) {
				popularModels.add(name);
			}
		}

		return popularModels;
	}

	public void printPopularModels(List<String> models) {
		System.out.println("=== Popular Used Car Models in Chennai ===");
		for (int i = 0; i < models.size(); i++) {
			System.out.println((i + 1) + ". " + models.get(i));
		}

		System.out.println("Total popular models found: " + models.size());

	}

}
