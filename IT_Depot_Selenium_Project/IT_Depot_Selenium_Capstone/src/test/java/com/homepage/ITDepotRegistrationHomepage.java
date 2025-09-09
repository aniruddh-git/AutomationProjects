package com.homepage;

import java.util.Set;

import org.junit.Assert;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

 

public class ITDepotRegistrationHomepage {
	
	WebDriver driver;
	
	//By ClicKLogin = By.partialLinkText("Login / Sign Up");
	//By ClickHere = By.cssSelector("#LoginModal > div > div > div > div > div.col-md-8 > div.px-2 > p.text-center.font-weight-bold.font-size85.mt-3 > a");
	By ClickHere = By.linkText("here");
	By UNAME = By.xpath("//input[@id='uname']");
	By PNO = By.xpath("//input[@id='mobile']");
	By LoginMail = By.xpath("//input[@id='emailid']");
	By IPAssword = By.xpath("//input[@id='passward']");
	By ConfrimPassword = By.xpath("//input[@id='cpassward']");
	By ClickOnRegister = By.xpath("//button[@class='btn btn-block btn-danger checkout-page-button']");
	By InvaliMessage = By.xpath("//form[@id=\"register_signup\"]/div[7]/label/span");
	
	public ITDepotRegistrationHomepage(WebDriver driver) {
		
		this.driver = driver;
		
		
	}
	
	
	public void clickonLogin() throws InterruptedException {
		
//		WebElement Login = driver.findElement(ClicKLogin);
//		Login.click();
//		Thread.sleep(3000);
		
//        String parentHandle = driver.getWindowHandle();
		
		driver.findElement(By.partialLinkText("Login / Sign Up")).click();
		
		Thread.sleep(3000);
		
//		Set<String> handles = driver.getWindowHandles();
		
	}
	
	public void ClickHere() throws InterruptedException {
		WebElement Here = driver.findElement(ClickHere);
		Here.click();
		Thread.sleep(3000);
	}
	
	public void invaliUserDetails(String name, String phoneno, String gmail, String IPassword, String Cpassword) {
		
		WebElement Username = driver.findElement(UNAME);
		Username.sendKeys(name);
		
		WebElement PhoneNumber = driver.findElement(PNO);
		PhoneNumber.sendKeys(phoneno);
		
		WebElement Mail = driver.findElement(LoginMail);
		Mail.sendKeys(gmail);
		
		WebElement InitialPassword = driver.findElement(IPAssword);
		InitialPassword.sendKeys(IPassword);
		
		WebElement Password = driver.findElement(ConfrimPassword);
		Password.sendKeys(Cpassword);
		
		
		WebElement Register = driver.findElement(ClickOnRegister);
		Register.click();
		
		WebElement invalipassword = driver.findElement(InvaliMessage);
		
		String Message = invalipassword.getText();
		System.out.println(Message);
		Assert.assertEquals("Invalid Email ID", Message);
		
		try {
			Thread.sleep(3000);
		} catch (InterruptedException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		
	}
	
	
	public void UserDetails(String Uname, String phoneNo, String email, String password, String confrimpassword) throws InterruptedException {
		
		WebElement Username = driver.findElement(UNAME);
		Username.sendKeys(Uname);
		
		WebElement PhoneNumber = driver.findElement(PNO);
		PhoneNumber.sendKeys(phoneNo);
		
		WebElement Mail = driver.findElement(LoginMail);
		Mail.sendKeys(email);
		
		WebElement InitialPassword = driver.findElement(IPAssword);
		InitialPassword.sendKeys(password);
		
		WebElement Password = driver.findElement(ConfrimPassword);
		Password.sendKeys(confrimpassword);
		
		
	}
		
    public void ClickRegister() throws InterruptedException {
		WebElement Register = driver.findElement(ClickOnRegister);
		Register.click();
		
		Thread.sleep(3000);
		
		
		
		
	}
	
	
	
	
	}
	
	
	
	


