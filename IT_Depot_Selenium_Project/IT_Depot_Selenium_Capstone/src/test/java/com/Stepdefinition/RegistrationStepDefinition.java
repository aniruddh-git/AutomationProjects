package com.Stepdefinition;

import org.openqa.selenium.WebDriver;

import com.CucumberCapstone.BrowserClass;
import com.homepage.ITDepotLoginHomePage;
import com.homepage.ITDepotRegistrationHomepage;

import io.cucumber.java.After;
import io.cucumber.java.en.And;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;

public class RegistrationStepDefinition {
	
	WebDriver driver;
	
	private ITDepotRegistrationHomepage itDepotregistrationPage;
	
	public RegistrationStepDefinition() {
		driver = BrowserClass.getChromeDriver();
		itDepotregistrationPage = new ITDepotRegistrationHomepage(driver);
	}
	
	@Given("User Open the Depot form")
	public void user_open_the_depot_form() {
		driver.navigate().to("https://www.theitdepot.com");
	   
	}

	@And("User click on loginhere button")
	public void user_click_on_loginhere_button() throws InterruptedException {
		
		itDepotregistrationPage.clickonLogin();
	  
	}

	@When("User click on here button")
	public void user_click_on_here_button() throws InterruptedException {
		
		itDepotregistrationPage.ClickHere();
	    
	}
	
	@And("Enter the (.*) and (.*) and (.*) and (.*) and (.*) in the textboxes")
	public void Enter_the_name_and_phoneno_and_gmail_and_IPassword_and_Cpassword_in_the_textboxes(String name, String phoneno, String gmail, String IPassword, String Cpassword) throws InterruptedException {
		itDepotregistrationPage.UserDetails(name, phoneno, gmail, IPassword, Cpassword);
		
		Thread.sleep(3000);
	}
	
	@And("Click on Register")
	public void click_on_register() throws InterruptedException {
		itDepotregistrationPage.ClickRegister();
		
	}

	@Then("User Should not Navigate to DepotPage")
	public void user_should_not_navigate_to_depot_page() {
		
		System.out.println("Should not Navigate to HomePage");
	    
	}
	
	
	
	@Given("User Open the ITDepot Browser")
	public void user_open_the_it_depot_browser() {
		driver.navigate().to("https://www.theitdepot.com");
	}

	@And("User Click on Loginbutton")
	public void user_click_on_loginbutton() throws InterruptedException {
		
		itDepotregistrationPage.clickonLogin();
	   
	}

	@When("User Click on Register button")
	public void user_click_on_register_button() throws InterruptedException {
		
		itDepotregistrationPage.ClickHere();
	    
	}
	
	@And("^Enter the (.*) and (.*) and (.*) and (.*) and (.*) in the textboxes$")
	public void enter_the_uname_and_phone_no_and_email_and_password_and_confrimpassword_in_the_textboxes(String Uname, String phoneNo, String email, String password, String confrimpassword) throws InterruptedException {
		
		itDepotregistrationPage.UserDetails(Uname, phoneNo, email, password, confrimpassword);
//		
		Thread.sleep(3000);
		
	}
	
	@And("User Should Click on Register")
	public void user_should_click_on_register() throws InterruptedException {
		itDepotregistrationPage.ClickRegister();
	}


	@And("User Navigate to Homepage")
	public void user_navigate_to_homepage() {
		
		System.out.println("Navigate to HomePage");
	    
	}
	@Then("User Quit the ITDepotpage")
	public void User_quit_the_itdepotpage() {
		driver.quit();
	}



}
