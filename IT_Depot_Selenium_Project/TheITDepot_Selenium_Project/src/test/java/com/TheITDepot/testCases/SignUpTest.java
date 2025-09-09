package com.TheITDepot.testCases;

import java.io.IOException;

import org.openqa.selenium.WebDriver;
import org.testng.Assert;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

import com.TheITDepot.browser.Browser;
import com.TheITDepot.dataprovider.ExcelDataProvider;
import com.TheITDepot.pages.HomePage;
import com.TheITDepot.pages.SignUpPage;
import com.TheITDepot.util.ConfigProperties;

public class SignUpTest extends Browser {
	
	WebDriver driver;

	@BeforeClass
	public void setUp() {
		driver=browser();
	}
	
	@DataProvider(name = "signupdata")
	public Object[][] provideSignUpData() throws IOException{
		Object[][] data = ExcelDataProvider.getSignUpDetails();
		return data;
		
	}
	
	@Test(dataProvider = "signupdata")
	public void signUp(String name,String mobile,String email,String password,String confirmPassword) throws InterruptedException, IOException {
		HomePage homePage = new HomePage(driver);
		homePage.clickOnLoginSignUpButton();
		Thread.sleep(5000);
		SignUpPage signUpPage = new SignUpPage(driver);
		signUpPage.clickOnSignUpButton();
		Thread.sleep(5000);
		signUpPage.fillSignUpDetails(name,mobile,email,password,confirmPassword);
		signUpPage.clickOnRegisterButton();
		Thread.sleep(3000);
//		ConfigProperties.setEmailPasswordFromExcel();
		ConfigProperties.setEmailPassword(email,password);
		Assert.assertEquals("My Account",signUpPage.myAccountPageText());
	}
	
	
	@AfterClass
	public void tearDown() {
		driver.quit();
	}
}
