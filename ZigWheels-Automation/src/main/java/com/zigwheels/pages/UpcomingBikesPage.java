package com.zigwheels.pages;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

import com.zigwheels.base.BasePage;

public class UpcomingBikesPage extends BasePage {

	private By bikeCards = By.xpath("//ul[@id='modelList']/li[contains(@class,'modelItem')]");
	private By bikeName   = By.xpath(".//a[@data-track-label='model-name']");
    private By bikePrice  = By.xpath(".//div[contains(@title,'Ex-Showroom Price')]");
    private By launchDate = By.xpath(".//div[contains(text(),'Expected Launch')]");
    
	public UpcomingBikesPage(WebDriver driver) {
		super(driver);
	}
	
	public void selectHonda() {
		WebElement hondaFilter = driver.findElement(By.xpath("//a[@data-track-label='filter-by-brand' and normalize-space()='Honda']"));
		scrollIntoView(hondaFilter);
		jsclick(hondaFilter);
	}
	
	public int findBikesUnder4Lakhs() {
		List<WebElement> cards = driver.findElements(bikeCards);
		int count = 0;
		for(WebElement card : cards) {
			try {
				String name = card.findElement(bikeName).getAttribute("title").trim();
				String priceText = card.findElement(bikePrice).getText().trim();
				String date = card.findElement(launchDate).getText().trim();
				String dataPriceAttr = card.getAttribute("data-price");
                long priceInRupees = Long.parseLong(dataPriceAttr.trim());
                
                if (priceInRupees > 0 && priceInRupees < 400000) {
                    count++;
                    System.out.println("Bike Name  : " + name);
                    System.out.println("Price      : " + priceText);
                    System.out.println("Launch Date: " + date);
                    System.out.println("------------------------------------------");
                }
			}catch(Exception e) {
				System.out.println("Skipping a card: " + e.getMessage());
			}
		}
		System.out.println("Total bikes under 4 Lac: " + count);
		
		return count;
	}

}
