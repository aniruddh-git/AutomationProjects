package com.TheITDepot.pages;

import java.time.Duration;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class HomePage {
	
	WebDriver webDriver;
	WebDriverWait wait;
	
	@FindBy(linkText = "Login / Sign Up")
	private WebElement LoginSignUpButton;
	
	@FindBy(linkText = "E-Gift")
	private WebElement EGiftButton;
	
	@FindBy(linkText = "Logout")
	private WebElement logoutButton;

	//div[@class='col-md-3']/p/a[2]
	
	public HomePage(WebDriver driver) {
		this.webDriver=driver;
		PageFactory.initElements(driver, this);
		wait = new WebDriverWait(driver, Duration.ofSeconds(20));

		
	}
	
	//Actions
	public void clickOnLoginSignUpButton() {
		wait.until(ExpectedConditions.visibilityOf(LoginSignUpButton));
		LoginSignUpButton.click();
	}
	
	public String getLoginSignUpButtonText() {
		String text = LoginSignUpButton.getText();
		return  text;
	}
	
	public void clickOnEGiftButton() {
		wait.until(ExpectedConditions.visibilityOf(EGiftButton));
		EGiftButton.click();
	}
	
	public void clickOnlogoutButton() {
//		wait.until(ExpectedConditions.visibilityOf(logoutButton));
		logoutButton.click();
	}
}
