Feature: SignUp on TheItDepot Website
  User Should be able to register to the website
  In order to login and access the website's features

	@SignUp
  Scenario Outline: Successful SignUp on TheItDepot Website
    Given user is on the theitdepot homepage
    When user clicks the LoginSignUp Button
    And user clicks the Sign Up here
    Then user should navigate to the signUp form
    When user fills required details in the signup form '<Name>','<Mobile Number>','<Email>','<Set Password>','<Confirm Password>'
    And user clicks the Register Button
    Then user should be registered and logged in to theitdepot website
    Then user clicks on the sign out button and quits the browser

    Examples: 
      | Name      | Mobile Number | Email                 | Set Password | Confirm Password |
      | Aniruddha |    9876545678 | aniruddha35@gmail.com |       123456 |           123456 |