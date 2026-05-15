package com.zigwheels.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

import com.zigwheels.base.BasePage;

public class HomePage extends BasePage {
	By bikesMenu = By.xpath("//*[@id='headerNewVNavWrap']/nav/ul/li[3]");
	By moreMenu = By.xpath("//*[@id='headerNewVNavWrap']/nav/ul/li[5]");

	By usedCars = By.xpath("//a[@title='Used Cars']");
	
	By upcomingBikes = By.xpath("//a[@title='Upcoming Bikes']");
	public HomePage(WebDriver driver) {
		super(driver);
	}

	public void goToUpcomingBikes() {
		WebElement newBikesMenu = driver.findElement(bikesMenu);
		WebElement upcomingBikesLink = driver.findElement(upcomingBikes);
        hover(newBikesMenu);
        click(upcomingBikesLink);
        System.out.println("[INFO] Navigated to Upcoming Bikes page");
    }
	
	public void goToUsedCars() {
		WebElement usedCarsMenu = driver.findElement(moreMenu);
		WebElement usedCarsLink = driver.findElement(usedCars);
        hover(usedCarsMenu);
        click(usedCarsLink);
        System.out.println("[INFO] Navigated to Used Cars page");
	}
	
	public void goToLogin() {
		WebElement loginBtn = driver.findElement(By.xpath("//div[@role='button']"));
		jsclick(loginBtn);
	}
	
	public void search(String modelName) {
		WebElement searchbox = driver.findElement(By.id("headerSearch"));
		searchbox.clear();
		sendKeys(searchbox, modelName);
	}
}

