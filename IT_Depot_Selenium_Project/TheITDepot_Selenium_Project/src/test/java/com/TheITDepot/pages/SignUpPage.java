package com.TheITDepot.pages;

import java.time.Duration;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class SignUpPage {
	
	WebDriver webDriver;
	WebDriverWait wait;

	
	@FindBy(linkText = "here")
	private WebElement signUpButton;
	
	@FindBy(xpath ="//form[@id='register_signup']/div/input[@id='uname']")
	private WebElement nameElement;
	
	@FindBy(xpath = "//form[@id='register_signup']/div/input[@id='mobile']")
	private WebElement mobileElement;
	
	@FindBy(xpath = "//form[@id='register_signup']/div/input[@id='emailid']")
	private WebElement emailElement;
	
	@FindBy(xpath = "//form[@id='register_signup']/div/input[@id='passward']")
	private WebElement passwordElement;
	
	@FindBy(xpath = "//form[@id='register_signup']/div/input[@id='cpassward']")
	private WebElement confirmPasswordElement;
	
	@FindBy(xpath = "//form[@id='register_signup']/div/button[@name='submit']")
	private WebElement registerButtonElement;
	
	@FindBy(xpath = "//div[@class='col-md pl-md-5 text-md-left text-center']/h1")
	private WebElement myAccountMessage;
	
	@FindBy(xpath = "//form[@id='register_signup']/div[7]/label/span")
	private WebElement alreadyRegisteredMessage;
	//This email address is already exists. Please try another email address.
	
	
	public SignUpPage(WebDriver driver) {
		this.webDriver=driver;
		PageFactory.initElements(driver, this);
		wait = new WebDriverWait(driver, Duration.ofSeconds(20));

	}
	
	//Actions
	public void clickOnSignUpButton() {
	    wait.until(ExpectedConditions.visibilityOf(signUpButton));
		signUpButton.click();
	    wait.until(ExpectedConditions.visibilityOf(nameElement));

	}
	
	public void fillSignUpDetails(String name,String mobile,String email,String password,String confirmPassword) throws InterruptedException {
		nameElement.sendKeys(name);
		mobileElement.sendKeys(mobile);
		emailElement.sendKeys(email);
		passwordElement.sendKeys(password);
		confirmPasswordElement.sendKeys(confirmPassword);
		Thread.sleep(3000);
		
	}
	
	public void clickOnRegisterButton(){
		registerButtonElement.click();
	    wait.until(ExpectedConditions.visibilityOf(myAccountMessage));
	}
	
	public String myAccountPageText() {
		String text = myAccountMessage.getText();
		return text;
	}
	
	public String alreadyRegisteredAccountText() {
		String text = alreadyRegisteredMessage.getText();
		return text;
	}
}
