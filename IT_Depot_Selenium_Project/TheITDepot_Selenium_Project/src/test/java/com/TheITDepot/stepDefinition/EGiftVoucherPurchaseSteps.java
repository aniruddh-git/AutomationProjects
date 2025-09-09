package com.TheITDepot.stepDefinition;

import java.io.IOException;

import org.openqa.selenium.WebDriver;
import org.testng.Assert;

import com.TheITDepot.browser.Browser;
import com.TheITDepot.pages.CheckoutPage;
import com.TheITDepot.pages.EGiftVoucherPage;
import com.TheITDepot.pages.HomePage;
import com.TheITDepot.pages.SignInPage;
import com.TheITDepot.util.ScreenShot;

import io.cucumber.java.en.And;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;

public class EGiftVoucherPurchaseSteps extends Browser {
	
	WebDriver driver;
	HomePage homePage;
	SignInPage signInPage;
	EGiftVoucherPage eGiftVoucherPage;
	CheckoutPage checkoutPage;
	
	@Given("the user is on the homepage")
	public void the_user_is_on_the_homepage() throws InterruptedException {
		driver=browser();
	}
	
	@When("the user clicks on LoginSignUp button enters the login details")
	public void the_user_clicks_on_login_sign_up_button_enters_the_login_details() throws InterruptedException {
		homePage = new HomePage(driver);
		homePage.clickOnLoginSignUpButton();
		signInPage = new SignInPage(driver);
		signInPage.fillSignInDetails();
	}
	
	@And("the user clicks on Signin Button")
	public void the_user_clicks_on_signin_button() throws InterruptedException {
		signInPage.clickOnSignInButton();
	}
	
	@Then("the user should be sign in to the website")
	public void the_user_should_be_sign_in_to_the_website() {
		Assert.assertEquals("My Account",signInPage.myAccountPageText());
	}
	
	@When("user clicks the egift card button")
	public void user_clicks_the_egift_card_button() throws InterruptedException {
		homePage.clickOnEGiftButton();	    
	}

	@Then("the user should navigate to the e-gift page")
	public void the_user_should_navigate_to_the_e_gift_page() {
		eGiftVoucherPage = new EGiftVoucherPage(driver);
	    Assert.assertEquals("e-Gift Voucher", eGiftVoucherPage.eGiftVoucherPageMessage());
	}

	@When("user fills the required card details {string},{string},{string},{string},{string},{string},{string}")
	public void user_fills_the_required_details(String receiverName, String email, String confirmEmail, String amount, String quantity, String senderName, String message) throws InterruptedException {
		eGiftVoucherPage.fillEGiftCardDetails(receiverName,email,confirmEmail,amount,quantity,senderName,message);
		checkoutPage = new CheckoutPage(driver);
	}

	@And("user clicks on buy egift voucher")
	public void user_clicks_on_buy_egift_voucher() {
		eGiftVoucherPage.clickOnBuyEGiftVoucher();
	}

	@Then("the user should navigate to the checkout page")
	public void the_user_should_navigate_to_the_checkout_page() {
		Assert.assertEquals("Checkout",eGiftVoucherPage.checkOutPageMessage());
	}
	
	@When("user adds the delivery address details {string},{string},{string},{string},{string},{string},{string},{string}")
	public void user_adds_the_delivery_address_details(String title, String name, String city, String pincode, String state, String email, String mobileno, String address) throws InterruptedException {
		checkoutPage.clickOnAddAddress();
		checkoutPage.fillAddressInformation(title,name,city,pincode,state,email,mobileno,address);
		checkoutPage.clickOnUpdateButton();
	}
	
	@And("user adds the billing address details {string},{string},{string},{string},{string},{string},{string},{string}")
	public void user_adds_the_billing_address_details(String title, String name, String city, String pincode, String state, String email, String mobileno, String address) throws InterruptedException, IOException {
		checkoutPage.clickOnAddAddress();
		checkoutPage.fillAddressInformation2(title,name,city,pincode,state,email,mobileno,address);
		checkoutPage.clickOnUpdateButton();
	}

	@And("user selects the billing and delivery address {string},{string},{string},{string}")
	public void user_selects_the_billing_and_delivery_address(String name1, String address1, String name2, String address2) throws InterruptedException {
		checkoutPage.selectBillingAddress(name1,address1);
		checkoutPage.selectDeliveryAddress(name2,address2);
	}

	@And("user clicks on the continue to shipping courier")
	public void user_clicks_on_the_continue_to_shipping_courier() throws InterruptedException {
		checkoutPage.clickOnContinueToShoppingButton();
	}

	@Then("the user should navigate to the shipping information page")
	public void the_user_should_navigate_to_the_shipping_information_page() {
//		Assert.assertEquals("Courier Company", checkoutPage.shippingInformationMessage());
	}

	@When("user fills the required shipping information")
	public void user_fills_the_required_shipping_information() {
		checkoutPage.fillShippingInformation();

	}

	@And("user clicks on the continue to payment Button")
	public void user_clicks_on_the_continue_to_payment_Button() {
		checkoutPage.clickOnContinueToPaymentButton();
	}

	@Then("the user should navigate to the payment information page")
	public void the_user_should_navigate_to_the_payment_information_page() {
//		Assert.assertEquals("Payment Option", checkoutPage.paymentInformationMessage());
	}

	@When("user selects the payment option and fills the required details")
	public void user_selects_the_payment_option_and_fills_the_required_details() {
		checkoutPage.fillPaymentInformation();
	}

	@And("user clicks on the continue to order review Button")
	public void user_clicks_on_the_continue_to_order_review_Button() {
		checkoutPage.clickOnContinueToOrderReviewButton();
	}

	@Then("the user should navigate to the order review page")
	public void the_user_should_navigate_to_the_order_review_page() {
//		Assert.assertEquals("Place Order", checkoutPage.placeOrderMessage());
	}

	@When("user reviews the order and clicks on place order Button")
	public void user_reviews_the_order_and_clicks_on_place_order_Button() {
		checkoutPage.clickOnPlaceOrderButton();
	}

	@Then("the user should navigate to the order confirmation page")
	public void the_user_should_navigate_to_the_order_confirmation_page() {
	    ScreenShot screenShot = new ScreenShot(driver);
	    screenShot.screenshot("ORDER CONFIRMATION");
		Assert.assertEquals("ORDER CONFIRMATION",checkoutPage.orderConfirmMessage());
	}
	
	@Then("the user logs out of the website and exits the browser.")
	public void the_user_logs_out_of_the_website_and_exits_the_browser() {
		checkoutPage.logout();
	    driver.quit();
	}

}
