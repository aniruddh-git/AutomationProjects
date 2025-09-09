Feature: EGift Voucher on TheItDepot Website
  User Should be able to purchase the egift voucher 

	@EGiftPurchase
  Scenario Outline: Successful Purchase an e-gift voucher and place an order
    Given the user is on the homepage
    When the user clicks on LoginSignUp button enters the login details
    And the user clicks on Signin Button
    Then the user should be sign in to the website
    
    When user clicks the egift card button
    Then the user should navigate to the e-gift page
    
    When user fills the required card details '<ReceiverName>','<ReceiverEmail>','<ConfirmEmail>','<Amount>','<Quantity>','<SenderName>','<Message>'
    And user clicks on buy egift voucher
    Then the user should navigate to the checkout page
    
    When user adds the billing address details '<CourtesyTitle1>','<Name1>','<City1>','<Pincode1>','<State1>','<Email1>','<MobileNo1>','<Address1>'
    And user adds the delivery address details '<CourtesyTitle2>','<Name2>','<City2>','<Pincode2>','<State2>','<Email2>','<MobileNo2>','<Address2>'
    And user selects the billing and delivery address '<Name1>','<Address1>','<Name2>','<Address2>'
    Then user clicks on the continue to shipping courier
    Then the user should navigate to the shipping information page
    
    When user fills the required shipping information
    And user clicks on the continue to payment Button
    Then the user should navigate to the payment information page
    
    When user selects the payment option and fills the required details
    And user clicks on the continue to order review Button
    Then the user should navigate to the order review page
    
    When user reviews the order and clicks on place order Button
    Then the user should navigate to the order confirmation page
    Then the user logs out of the website and exits the browser.

    Examples: 
      | ReceiverName | ReceiverEmail       | ConfirmEmail        | Amount | Quantity | SenderName | Message            | CourtesyTitle1 | Name1 | City1      | Pincode1 | State1     | Email1           | MobileNo1   | Address1        	 | CourtesyTitle2 | Name2 | City2      | Pincode2 | State2     | Email2           | MobileNo2   | Address2        	     |
      | Aniruddha    | aniruddha@gmail.com | aniruddha@gmail.com |   100  |        1 | Amar       | Your Birthday Gift | Mr             | aman  | Bangaluru  |  460100  | Karnataka  | aman9@gmail.com  | 8587766351  | Adhya Residency	   | Mr             | Sam   | Bangaluru  |  560100  | Karnataka  | sam12@gmail.com  | 9887766554  | Hotel Sai Ram Suites   |
     