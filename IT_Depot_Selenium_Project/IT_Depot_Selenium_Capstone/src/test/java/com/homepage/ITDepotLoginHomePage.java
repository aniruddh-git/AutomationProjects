package com.homepage;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;




public class ITDepotLoginHomePage {
	
	WebDriver driver;
	String ActualValue;
	String ExpectedValue;
	//ExtentReports  extentReports;
	WebDriverWait wait;
	
	By ClickOnLogin = By.partialLinkText("Login / Sign Up");
	By welcome = By.xpath("//h5[@id='LoginModalTitle']");
	
	By Useremail = By.xpath("//input[@name='username']");
	By password = By.xpath("//input[@name='password']");
	By SignIn = By.xpath("//button[@class='btn btn-block btn-success']");
	By Image = By.xpath("//div[@class='toplogo']/a");
	By ClickOnITtrendingProducts = By.linkText("#TheITdepotTrending");
	By TrendingProducts = By.xpath("//h1[@class='font-weight-bold pl-md-2 text-md-left text-center']");
	By ClickOnProduct = By.partialLinkText("Intel Core i7-13700KF Processor");	
	By AddtoCart = By.xpath("//button[@class='btn btn-info btn-lg text-uppercase px-md-5 my-md-3 ml-md-3 font-size90']");
	By ProductQuantity = By.xpath("//input[@type='number']");
	By UpdateProduct = By.xpath("//a[@class='btn btn-info btn-sm']");
	By CheckOut = By.xpath("//div[@class='col text-center']/button[@class='btn btn-warning px-5 font-size85']");
	
	//By CheckOut = By.xpath("//div[@class='col-6 text-center text-md-left']/button");
	By billing = By.xpath("//button[@class='btn btn-warning px-5 SaveBillDyAddress']");
	By ShippingInfo = By.xpath("//input[@name='courier_id']");
	By Continuepayment = By.xpath("//button[@onclick='return SaveCourier()']");
	By gpayPayment = By.xpath("//input[@id='paymode1']");
	By ContinueOrder = By.xpath("//button[@onclick='return SavePayment();']");
	
	
	
	
	
	
	public ITDepotLoginHomePage(WebDriver driver) {
		
		this.driver = driver;
		wait = new WebDriverWait(driver, Duration.ofSeconds(10));

	}
	
	@BeforeMethod
	public void SignInDetails(String Userid, String Password) throws InterruptedException {
		
		WebElement Login = driver.findElement(ClickOnLogin);
		Login.click();
		
		
		wait.until(ExpectedConditions.visibilityOfElementLocated(welcome));
//		
//			Thread.sleep(3000);
		
		Assert.assertTrue(driver.findElement(welcome).getText().contains("Welcome Back"));
		
		
		WebElement EmailText = driver.findElement(Useremail);
		EmailText.sendKeys(Userid);
		
		WebElement UserPassword = driver.findElement(password);
		UserPassword.sendKeys(Password);
		
		WebElement ClickSignin = driver.findElement(SignIn);
		ClickSignin.click();
		
		WebElement ClickImage = driver.findElement(Image);
		ClickImage.click();
		
		 ActualValue = driver.getTitle();
		 ExpectedValue = "India's 1st and No 1 online store for all computer enthusiasts and gamers";
		
		Assert.assertEquals(ActualValue, ExpectedValue);
		
		Thread.sleep(3000);
		
			
		
	}
	
	public void TrendingLink() throws InterruptedException {
		
		WebElement Clicktrending = driver.findElement(ClickOnITtrendingProducts);
		Clicktrending.click();
		
		Thread.sleep(3000);
		
		Assert.assertTrue(driver.findElement(TrendingProducts).getText().contains("Trending Products"));
		
		
	}
		
		
		public void clickOnProduct() throws InterruptedException {
		
		WebElement Product = driver.findElement(ClickOnProduct);
		Product.click();
		
		WebElement AddToCart = driver.findElement(AddtoCart);
		
		AddToCart.click();
		
		WebElement quantity = driver.findElement(ProductQuantity);
		quantity.clear();
		quantity.sendKeys("3");
		
		Thread.sleep(3000);
		
		WebElement Quantity = driver.findElement(UpdateProduct);
		Quantity.click();
		
		Thread.sleep(3000);
		
		
//		 ActualValue = driver.getTitle();
//		 ExpectedValue = "Checkout";
//		
//		Assert.assertEquals(ActualValue, ExpectedValue);
		
		WebElement checkout = driver.findElement(CheckOut);
		checkout.click();
		
		Thread.sleep(3000);
		}
		
		public void CourierPaymentDetails() throws InterruptedException {
				
		WebElement ShippingCourier = driver.findElement(billing);
		ShippingCourier.click();
		
		Thread.sleep(3000);;
		
		WebElement SippingCharges = driver.findElement(ShippingInfo);
		SippingCharges.click();
		
		
		Thread.sleep(3000);
		}
		
		
		public void ContinuePayment() throws InterruptedException {
		
		WebElement ContinueOnPAyment = driver.findElement(Continuepayment);
		ContinueOnPAyment.click();
		
		Thread.sleep(3000);
		
		WebElement Gpay = driver.findElement(gpayPayment);
		Gpay.click();
		}
		
		public void Continuereview() throws InterruptedException {
			
		
		WebElement ContinueReview = driver.findElement(ContinueOrder);
		ContinueReview.click();
		
		Thread.sleep(2000);
		
		}
	
		@AfterMethod
		public void tearDown() {
			driver.quit();
		}
		
		
		
		
	}


