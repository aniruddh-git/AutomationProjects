package com.TheITDepot.testCases;

import org.openqa.selenium.WebDriver;
import org.testng.Assert;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

import com.TheITDepot.browser.Browser;
import com.TheITDepot.pages.HomePage;
import com.TheITDepot.pages.SignInPage;

public class SignInTest extends Browser {
	
	WebDriver driver;
	
	@BeforeClass
	public void setUp() {
		driver=browser();
	}
	
	@Test
	public void signIn() throws InterruptedException {
		HomePage homePage = new HomePage(driver);
		homePage.clickOnLoginSignUpButton();
		Thread.sleep(3000);
		SignInPage signInPage = new SignInPage(driver);
		signInPage.fillSignInDetails();
		signInPage.clickOnSignInButton();
		Assert.assertEquals("My Account",signInPage.myAccountPageText());
	}
	
	@AfterClass
	public void tearDown() {
		driver.quit();
	}
}
