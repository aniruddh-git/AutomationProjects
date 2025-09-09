package com.TheITDepot.testCases;

import org.openqa.selenium.WebDriver;
import org.testng.Assert;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

import com.TheITDepot.browser.Browser;
import com.TheITDepot.pages.EGiftVoucherPage;
import com.TheITDepot.pages.HomePage;
import com.TheITDepot.pages.SignInPage;

public class EGiftVoucherTest extends Browser{
	
	WebDriver driver;
	
	@BeforeClass
	public void setUp() {
		driver=browser();
	}
	
	@Test
	public void signIn(String receiverName, String email, String confirmEmail, String amount, String quantity, String senderName, String message) throws InterruptedException {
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
		eGift.fillEGiftCardDetails(receiverName, email, confirmEmail, amount, quantity, senderName, message);
		Thread.sleep(2000);
		eGift.clickOnBuyEGiftVoucher();
		Assert.assertEquals("Checkout",eGift.checkOutPageMessage());
		
		
	}
	
	@AfterClass
	public void tearDown() {
		driver.quit();
	}

}
