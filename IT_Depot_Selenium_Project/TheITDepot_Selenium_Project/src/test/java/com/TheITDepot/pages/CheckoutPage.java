package com.TheITDepot.pages;

import java.time.Duration;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;

import com.TheITDepot.util.ConfigProperties;

public class CheckoutPage {
	
	WebDriver webDriver;
	WebDriverWait wait;
	
	@FindBy(xpath = "//h5[@class='font-weight-bold']")
	private WebElement checkoutPageText;
	
	@FindBy(xpath = "//div[@class='card'][2]/descendant::button[4]")
	private WebElement addAddressButton;;
	
	@FindBy(xpath = "//div[@class='form-row py-2']/descendant::select[1]")
	private WebElement courtesyTitleDropdown;
	
	@FindBy(xpath = "//div[@class='form-row py-2']/descendant::input[1]")
	private WebElement nameTextBox;
	
	@FindBy(xpath = "//div[@class='form-row py-2']/descendant::input[2]")
	private WebElement cityTextBox;
	
	@FindBy(xpath = "//div[@class='form-row py-2']/descendant::input[3]")
	private WebElement pincodeInputBox;
	
	@FindBy(xpath = "//div[@class='form-row py-2']/descendant::select[2]")
	private WebElement stateDropDown;
	
	@FindBy(xpath = "//div[@class='form-row py-2']/descendant::input[6]")
	private WebElement emailTextBox;
	
	@FindBy(xpath = "//div[@class='form-row py-2']/descendant::input[7]")
	private WebElement mobileNoInputBox;
	
	@FindBy(xpath = "//div[@class='form-row py-2']/descendant::textarea")
	private WebElement addressInputBox;
	
	@FindBy(xpath = "//div[@class='modal-footer']/descendant::button[2]")
	private WebElement updateButton;
	
	@FindBy(xpath = "//div[@class='card'][2]/descendant::select[1]")
	private WebElement billingAddressDropDown;
	
	@FindBy(xpath = "//div[@class='card'][2]/descendant::select[2]")
	private WebElement deliveryAddressDropDown;
	
	@FindBy(xpath = "//div[@class='card'][2]/descendant::button[5]")
	private WebElement continueToShoppingButton;
	
	@FindBy(xpath = "//div[@id='step3-content']/descendant::td[3]/input")
	private WebElement radioButton;
	
	@FindBy(xpath = "//div[@class='form-row']/descendant::input[1]")
	private WebElement eGiftVoucherNumberInputBox;
	
	@FindBy(xpath = "//div[@class='form-row']/descendant::input[4]")
	private WebElement couponNumberInputBox;
	
	@FindBy(xpath = "//div[@class='form-row']/descendant::input[2]")
	private WebElement pinNumberInputBox;
	
	@FindBy(xpath = "//button[@class='btn btn-warning px-5']")
	private WebElement continueToPaymentButton;
	
	@FindBy(xpath = "//div[@id='step4-content']/div/form/table/descendant::input[3]")
	private WebElement GPayUPIRadioButton;
	
	@FindBy(xpath = "//div[@id='step4-content']/div/form/descendant::textarea")
	private WebElement orderCommentTextBox;
	
	@FindBy(xpath = "//div[@id='step4-content']/div/form/div/div/descendant::input[1]")
	private WebElement GSTInNumberInputBox;
	
	@FindBy(xpath = "//div[@id='step4-content']/div/form/descendant::button")
	private WebElement continueToOrderReviewButton;
	
	@FindBy(xpath = "//div[@id='step5-content']/div/form/descendant::button")
	private WebElement placeOrderButton;
	
	@FindBy(xpath = "//div[@class='accordion bg-white mt-4']/div[3]/descendant::th[1]")
	private WebElement shippingInfoText;
	
	@FindBy(xpath = "//div[@class='accordion bg-white mt-4']/div[4]/descendant::th[1]")
	private WebElement paymentOptionText;
	
	@FindBy(xpath = "//div[@class='accordion bg-white mt-4']/div[5]/descendant::button[2]")
	private WebElement placeOrderButtonText;
	
	@FindBy(xpath = "//div[@class='col-md-12']/h1")
	private WebElement orderConfirmMessageElement;
	
	@FindBy(linkText = "Logout")
	private WebElement logoutButton;
	

	public CheckoutPage(WebDriver driver) {
		this.webDriver=driver;
		PageFactory.initElements(driver, this);
		wait = new WebDriverWait(driver, Duration.ofSeconds(15)); 
	}
	
	//Actions
	public void clickOnAddAddress() throws InterruptedException {
		wait.until(ExpectedConditions.visibilityOf(checkoutPageText));
		wait.until(ExpectedConditions.elementToBeClickable(addAddressButton)).click();
	}
	
	public void fillAddressInformation(String title, String name, String city, String pincode, String state, String email, String mobileno, String address) {
		wait.until(ExpectedConditions.elementToBeClickable(courtesyTitleDropdown)).click();
		Select select = new Select(courtesyTitleDropdown);
		select.selectByVisibleText(title);
		nameTextBox.sendKeys(name);
		cityTextBox.sendKeys(city);
		pincodeInputBox.sendKeys(pincode);
		stateDropDown.click();
		Select select2 = new Select(stateDropDown);
		select2.selectByVisibleText(state);
		emailTextBox.sendKeys(email);
		mobileNoInputBox.sendKeys(mobileno);
		addressInputBox.sendKeys(address);
	}
	
	public void fillAddressInformation2(String title, String name, String city, String pincode, String state, String email, String mobileno, String address) {
		wait.until(ExpectedConditions.elementToBeClickable(courtesyTitleDropdown)).click();
		Select select = new Select(courtesyTitleDropdown);
		select.selectByVisibleText(title);
		nameTextBox.sendKeys(name);
		cityTextBox.sendKeys(city);
		pincodeInputBox.sendKeys(pincode);
		stateDropDown.click();
		Select select2 = new Select(stateDropDown);
		select2.selectByVisibleText(state);
		emailTextBox.sendKeys(email);
		mobileNoInputBox.sendKeys(mobileno);
		addressInputBox.sendKeys(address);
	}
	
	public void clickOnUpdateButton() throws InterruptedException {
		wait.until(ExpectedConditions.elementToBeClickable(updateButton)).click();
		Thread.sleep(3000);
	}
	
	public void selectBillingAddress(String name1, String address1) throws InterruptedException{
		wait.until(ExpectedConditions.elementToBeClickable(billingAddressDropDown)).click();
		String billingAddress = (name1+","+address1);
		Select select = new Select(billingAddressDropDown);
		select.selectByVisibleText(billingAddress);
	}
	
	public void selectDeliveryAddress(String name2, String address2) throws InterruptedException {
		Thread.sleep(2000);
		wait.until(ExpectedConditions.elementToBeClickable(deliveryAddressDropDown)).click();
		String deliveryAddress = (name2+","+address2);
		Select select = new Select(deliveryAddressDropDown);
		select.selectByVisibleText(deliveryAddress);
	} 
	
	public void clickOnContinueToShoppingButton() throws InterruptedException{
		wait.until(ExpectedConditions.visibilityOf(continueToShoppingButton));
		Thread.sleep(2000);
		wait.until(ExpectedConditions.elementToBeClickable(continueToShoppingButton)).click();
	}
	
	public void fillShippingInformation() {
		wait.until(ExpectedConditions.elementToBeClickable(radioButton)).click();
		eGiftVoucherNumberInputBox.sendKeys(ConfigProperties.getEGiftVoucherNumber());
		couponNumberInputBox.sendKeys(ConfigProperties.getCouponNumber());
		pinNumberInputBox.sendKeys(ConfigProperties.getPinNumber());
	}
	
	public void clickOnContinueToPaymentButton(){
		wait.until(ExpectedConditions.elementToBeClickable(continueToPaymentButton)).click();
	}
	
	public void fillPaymentInformation() {
		wait.until(ExpectedConditions.elementToBeClickable(GPayUPIRadioButton)).click();
		orderCommentTextBox.sendKeys(ConfigProperties.getOrderComment());
		GSTInNumberInputBox.sendKeys(ConfigProperties.getGSTInNumber());
	}
	
	public void clickOnContinueToOrderReviewButton() {
		wait.until(ExpectedConditions.elementToBeClickable(continueToOrderReviewButton)).click();
	}
	
	public void clickOnPlaceOrderButton() {
		wait.until(ExpectedConditions.elementToBeClickable(placeOrderButton)).click();
		wait.until(ExpectedConditions.visibilityOf(orderConfirmMessageElement));
	}
	
	public void logout() {
		wait.until(ExpectedConditions.visibilityOf(logoutButton));
		logoutButton.click();
	}
	
	public String shippingInformationMessage() {
		String message = shippingInfoText.getText();
		return message;
	}
	
	public String paymentInformationMessage() {
		String message = paymentOptionText.getText();
		return message;
	}
	
	public String placeOrderMessage() {
		String message = placeOrderButton.getText();
		return message;
	}
	
	public String orderConfirmMessage() {
		String message = orderConfirmMessageElement.getText();
		return message;
	}

 
	
}
