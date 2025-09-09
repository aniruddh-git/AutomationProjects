package com.Stepdefinition;

import java.time.Duration;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.annotations.BeforeMethod;

import com.CucumberCapstone.BrowserClass;
import com.ScreenShots.CaptureScreenShots;
import com.homepage.ITDepotLoginHomePage;

import io.cucumber.java.After;
import io.cucumber.java.en.And;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;



public class AddtoCartStepDefinition {
	
	WebDriver driver;
	BrowserClass browserclass;
	CaptureScreenShots captureScreenShots;
	
	private ITDepotLoginHomePage itdepotloginpage;
	
	
	
	public AddtoCartStepDefinition() 
	{

		driver = BrowserClass.getChromeDriver();
		//driver.navigate().to("https://www.theitdepot.com");
		itdepotloginpage = new ITDepotLoginHomePage(driver);
		driver.manage().timeouts().implicitlyWait(Duration.ofMillis(3000));

	}
	
	@Given("User Launch the ITDepot Browser")
	public void launch_the_it_depot_browser() {
		driver.navigate().to("https://www.theitdepot.com");
	}

	@And("^Enter the (.*) and (.*) in textbox and Click Login$")
	public void enter_the_userid_and_password_in_textbox_and_click_login(String Userid, String Password) throws InterruptedException {
		
		itdepotloginpage.SignInDetails(Userid, Password);
		captureScreenShots = new CaptureScreenShots(driver);
		captureScreenShots.screenshot("Login Successfully");
	   
	}

	@When("User Click on the Trending link")
	public void click_on_the_trending_link() throws InterruptedException {
		
		
		itdepotloginpage.TrendingLink();
		
	   
	}

	@And("User Click on the product and add to cart")
	public void user_click_on_the_product_and_add_to_cart() throws InterruptedException {
		
		itdepotloginpage.clickOnProduct();
		
	   
	}
	
	@And("User Click on CourierDetails for Payment")
	public void user_click_on_couruesdetails_for_payment() throws InterruptedException {
		
		itdepotloginpage.CourierPaymentDetails();
		
	}
	
	@And("User fill payment details")
	public void user_fill_payment_details() throws InterruptedException {
		
		itdepotloginpage.ContinuePayment();
		
	}
	
	@And("User Click on Continue Review")
	public void user_click_on_continue_review() throws InterruptedException {
		
		itdepotloginpage.Continuereview();
		captureScreenShots.screenshot("Order Review");
		
	}

	@Then("User Navigate to OrderConfirmation Page")
	public void user_navigate_to_orderconfirmation_page() {
		
		System.out.println("Navigate to OrderConfirmation Page");
	    
	}
	
	
	@After
	public void tearDown() {
		driver.quit();
	}
	
	

}
