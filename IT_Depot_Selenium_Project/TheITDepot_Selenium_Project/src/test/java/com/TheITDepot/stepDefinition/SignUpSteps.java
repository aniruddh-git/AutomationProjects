package com.TheITDepot.stepDefinition;

import java.io.IOException;

import org.openqa.selenium.WebDriver;
import org.testng.Assert;

import com.TheITDepot.browser.Browser;
import com.TheITDepot.pages.HomePage;
import com.TheITDepot.pages.SignInPage;
import com.TheITDepot.pages.SignUpPage;
import com.TheITDepot.util.ConfigProperties;
import com.TheITDepot.util.ScreenShot;

import io.cucumber.java.en.And;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;

public class SignUpSteps extends Browser{
	
	WebDriver driver;
	HomePage homePage;
	SignInPage signInPage;
	SignUpPage signUpPage;
	
	@Given("user is on the theitdepot homepage")
	public void user_is_on_the_theitdepot_homepage() {
	    driver = browser();
	}

	@When("user clicks the LoginSignUp Button")
	public void user_clicks_the_login_sign_up_button() {
		homePage = new HomePage(driver);
		homePage.clickOnLoginSignUpButton();
	}

	@And("user clicks the Sign Up here")
	public void user_clicks_the_sign_up_here() {
		signUpPage = new SignUpPage(driver);
		signUpPage.clickOnSignUpButton();   
	}
	
	@Then("user should navigate to the signUp form")
	public void user_should_navigate_to_the_sign_up_form() {
	}

	@When("user fills required details in the signup form {string},{string},{string},{string},{string}")
	public void user_fills_required_details_in_the_signup_form(String name,String mobile,String email,String password,String confirmPassword) throws InterruptedException, IOException {
		signUpPage.fillSignUpDetails(name,mobile,email,password,confirmPassword);
		ConfigProperties.setEmailPassword(email,password);
	}

	@And("user clicks the Register Button")
	public void user_clicks_the_register_button() {
		signUpPage.clickOnRegisterButton();
	}

	@Then("user should be registered and logged in to theitdepot website")
	public void user_should_be_registered_and_logged_in_to_theitdepot_website() {
	    ScreenShot screenShot = new ScreenShot(driver);
	    screenShot.screenshot("Successfull SignUp");
		Assert.assertEquals("My Account",signUpPage.myAccountPageText());
	}
	
	@Then("user clicks on the sign out button and quits the browser")
	public void user_clicks_on_the_sign_out_button_and_quits_the_browser() {
		homePage.clickOnlogoutButton();
	    driver.quit();
	}

}
