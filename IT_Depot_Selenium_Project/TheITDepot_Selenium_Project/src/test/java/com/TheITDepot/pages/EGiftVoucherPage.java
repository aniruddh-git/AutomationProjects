package com.TheITDepot.pages;

import java.time.Duration;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class EGiftVoucherPage {
	
	WebDriver webDriver;
	WebDriverWait wait;
	
	@FindBy(xpath = "//div[@class='col-md pl-md-5 text-md-left text-center']/h5")
	private WebElement giftVoucherPageText;
	
	@FindBy(xpath = "//div[@class='col-md-6']/descendant::input[1]")
	private WebElement receiverNameTextBox;
	
	@FindBy(xpath = "//div[@class='col-md-6']/descendant::input[2]")
	private WebElement receiverEmailTextBox;
	
	@FindBy(xpath = "//div[@class='col-md-6']/descendant::input[3]")
	private WebElement reTypeEmailTextBox;
	
	@FindBy(xpath = "//div[@class='col-md-6']/descendant::input[4]")
	private WebElement eGiftAmountTextBox;
	
	@FindBy(xpath = "//div[@class='col-md-6']/descendant::input[5]")
	private WebElement eGiftQuantityTextBox;
	
	@FindBy(xpath = "//div[@class='form-row mt-3']/descendant::input[6]")
	private WebElement senderNameTextBox;
	
	@FindBy(xpath = "//div[@class='form-row mt-3']/descendant::textarea")
	private WebElement messageBox;
	
	@FindBy(xpath = "//div[@class='form-row mt-3']/descendant::button")
	private WebElement buyEGiftVoucherButton;
	
	@FindBy(xpath = "//div[@class='col-md-9 py-2']/h5")
	private WebElement checkoutMessage;
	
	

	public EGiftVoucherPage(WebDriver driver) {
		this.webDriver=driver;
		PageFactory.initElements(driver,this);
		wait = new WebDriverWait(driver, Duration.ofSeconds(15)); 
	}
	
	//actions
	public void fillEGiftCardDetails(String receiverName, String email, String confirmEmail, String amount, String quantity, String senderName, String message) {
		wait.until(ExpectedConditions.visibilityOf(giftVoucherPageText));
		receiverNameTextBox.sendKeys(receiverName);
		receiverEmailTextBox.sendKeys(email);
		reTypeEmailTextBox.sendKeys(confirmEmail);
		eGiftAmountTextBox.clear();
		eGiftAmountTextBox.sendKeys(amount);
		eGiftQuantityTextBox.sendKeys(quantity);
		senderNameTextBox.sendKeys(senderName);
		messageBox.sendKeys(message);
	}
	
	public void clickOnBuyEGiftVoucher() {
		buyEGiftVoucherButton.click();
	    wait.until(ExpectedConditions.visibilityOf(checkoutMessage));
	}
	
	public String eGiftVoucherPageMessage() {
		String message = giftVoucherPageText.getText();
		return message;
	}
	
	public String checkOutPageMessage() {
		String message = checkoutMessage.getText();
		return message;
	}
	
}

