package com.TheITDepot.testCases;

import org.openqa.selenium.WebDriver;
import org.testng.Assert;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

import com.TheITDepot.browser.Browser;
import com.TheITDepot.pages.CheckoutPage;
import com.TheITDepot.pages.EGiftVoucherPage;
import com.TheITDepot.pages.HomePage;
import com.TheITDepot.pages.SignInPage;

public class CheckoutPageTest extends Browser{
	
	WebDriver driver;
	
	
	@BeforeClass
	public void setUp() {
		driver=browser();
	}
	
	@Test
	public void buyEGiftCard(String receiverName, String email, String confirmEmail, String amount, String quantity, String senderName, String message) throws InterruptedException {
		HomePage homePage = new HomePage(driver);
		homePage.clickOnLoginSignUpButton();
		Thread.sleep(3000);
		SignInPage signInPage = new SignInPage(driver);
		signInPage.fillSignInDetails();
		signInPage.clickOnSignInButton();
		Thread.sleep(5000);
		homePage.clickOnEGiftButton();
		Thread.sleep(5000);
		EGiftVoucherPage eGift = new EGiftVoucherPage(driver);
		eGift.fillEGiftCardDetails(receiverName,email,confirmEmail,amount,quantity,senderName,message);
		Thread.sleep(2000);
		eGift.clickOnBuyEGiftVoucher();
	}
	
	@Test
	public void checkOut(String title, String name, String city, String pincode, String state, String email, String mobileno, String address) throws InterruptedException {
		CheckoutPage checkout = new CheckoutPage(driver);
		checkout.clickOnAddAddress();
		checkout.fillAddressInformation(title,name,city,pincode,state,email,mobileno,address);
		checkout.clickOnUpdateButton();
//		checkout.selectBillingAddress();
//		checkout.selectDeliveryAddress();
		checkout.clickOnContinueToShoppingButton();
		checkout.fillShippingInformation();
		checkout.clickOnContinueToPaymentButton();
		checkout.fillPaymentInformation();
		checkout.clickOnContinueToOrderReviewButton();
		checkout.clickOnPlaceOrderButton();
		Assert.assertEquals("ORDER CONFIRMATION",checkout.orderConfirmMessage());
	}
		
	@AfterClass
	public void tearDown() {
		driver.quit();
	}
}
