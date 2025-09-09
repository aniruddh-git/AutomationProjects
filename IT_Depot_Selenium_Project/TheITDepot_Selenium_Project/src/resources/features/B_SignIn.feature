Feature: SignIn on TheItDepot Website
  User Should be able to SignIn to the website
  In order to access the website's features
	
	@Login
  Scenario: Successful SignIn and SignOut on TheItDepot Website
    Given the user is on the theitdepot homepage
    When user clicks on the LoginSignUp Button
    Then the user should navigate to the SignIn form
    When user fills required details in the SignIn form.
    And user clicks the SignIn Button
    Then the user should be sign in to theitdepot website
    Then the user clicks on the sign out button and quits the browser