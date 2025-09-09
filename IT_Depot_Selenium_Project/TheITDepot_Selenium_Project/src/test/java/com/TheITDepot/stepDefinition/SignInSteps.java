package com.TheITDepot.stepDefinition;

import org.openqa.selenium.WebDriver;
import org.testng.Assert;

import com.TheITDepot.browser.Browser;
import com.TheITDepot.pages.HomePage;
import com.TheITDepot.pages.SignInPage;
import com.TheITDepot.util.ScreenShot;

import io.cucumber.java.en.And;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;

public class SignInSteps extends Browser{
	
	WebDriver driver;
	HomePage homePage;
	SignInPage signInPage;
	
	@Given("the user is on the theitdepot homepage")
	public void the_user_is_on_the_theitdepot_homepage() {
		driver = browser();
	}

	@When("user clicks on the LoginSignUp Button")
	public void user_clicks_on_the_login_sign_up_button() {
		homePage = new HomePage(driver);
		homePage.clickOnLoginSignUpButton();
	}

	@Then("the user should navigate to the SignIn form")
	public void the_user_should_navigate_to_the_sign_in_form() {
		signInPage = new SignInPage(driver);
//	    Assert.assertEquals("Welcome Back", signInPage.signInPageText());
	}

	@When("user fills required details in the SignIn form.")
	public void user_fills_required_details_in_the_sign_in_form() {
	    signInPage.fillSignInDetails();
	}

	@And("user clicks the SignIn Button")
	public void user_clicks_the_sign_in_button() {
	    signInPage.clickOnSignInButton();
	}

	@Then("the user should be sign in to theitdepot website")
	public void the_user_should_be_sign_in_to_theitdepot_website() {
		Assert.assertEquals("My Account",signInPage.myAccountPageText());
	}
	
	@Then("the user clicks on the sign out button and quits the browser")
	public void the_user_clicks_on_the_sign_out_button_and_quits_the_browser() {
	    ScreenShot screenShot = new ScreenShot(driver);
	    screenShot.screenshot("Successfull Login");
	    homePage.clickOnlogoutButton();
	    driver.quit();
	}

}
