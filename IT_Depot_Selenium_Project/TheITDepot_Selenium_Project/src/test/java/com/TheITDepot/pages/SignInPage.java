package com.TheITDepot.pages;

import java.time.Duration;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import com.TheITDepot.util.ConfigProperties;

public class SignInPage {
	
	WebDriver webDriver;
	WebDriverWait wait;
	
	@FindBy(xpath = "//h5[@id='LoginModalTitle']")
	private WebElement welcomeText;
	
	@FindBy(xpath = "//form[@id='itdepot-sign-in']/descendant::input[1]")
	private WebElement emailInputBox;
	
	@FindBy(xpath = "//form[@id='itdepot-sign-in']/descendant::input[2]")
	private WebElement passwordInputBox;
	
	@FindBy(xpath = "//form[@id='itdepot-sign-in']/descendant::button")
	private WebElement signInButton;
	
	@FindBy(xpath = "//div[@class='col-md pl-md-5 text-md-left text-center']/h1")
	private WebElement myAccountMessage;
	
	public SignInPage(WebDriver driver) {
		this.webDriver=driver;
		PageFactory.initElements(driver, this);
		wait = new WebDriverWait(driver, Duration.ofSeconds(15));
	}
	
	//Actions
	
	public void fillSignInDetails() {
		wait.until(ExpectedConditions.visibilityOf(welcomeText));
		emailInputBox.sendKeys(ConfigProperties.getEmail());
		wait.until(ExpectedConditions.visibilityOf(passwordInputBox));
		passwordInputBox.sendKeys(ConfigProperties.getPassword());
	}
	
	public void clickOnSignInButton() {
		signInButton.click();
		wait.until(ExpectedConditions.visibilityOf(myAccountMessage));
	}
	
	public String signInPageText() {
//	    wait.until(ExpectedConditions.visibilityOf(myAccountMessage));
		String text = welcomeText.getText();
		return text;
		
	}
	
	public String myAccountPageText() {
//	    wait.until(ExpectedConditions.visibilityOf(myAccountMessage));
		String text = myAccountMessage.getText();
		return text;
	}
	

}
