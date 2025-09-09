package com.TheITDepot.pages;

import java.time.Duration;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class OrderConfirmationPage {
	
	WebDriver webDriver;
	WebDriverWait wait;
	
	@FindBy(xpath = "//div[@class='col-md-12']/h1")
	WebElement confirmOrderMessage;
	
	public OrderConfirmationPage(WebDriver driver) {
		this.webDriver=driver;
		PageFactory.initElements(driver, this);
		wait = new WebDriverWait(driver, Duration.ofSeconds(10));

	}
	
	//Actions
	
	public String orderConfirmMessage() {
		wait.until(ExpectedConditions.visibilityOf(confirmOrderMessage));
		String message = confirmOrderMessage.getText();
		return message;
	}

}
