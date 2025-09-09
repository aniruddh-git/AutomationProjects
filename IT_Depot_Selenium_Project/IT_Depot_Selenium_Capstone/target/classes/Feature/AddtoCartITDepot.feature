@ITDepotLogin
Feature: Checking the Login Functionality

  @LoginITDepot
  Scenario Outline: Login cart Functionality and Add Product to Cart
    Given User Launch the ITDepot Browser
    And Enter the <Userid> and <Password> in textbox and Click Login
    When User Click on the Trending link
    And User Click on the product and add to cart
    And User Click on CourierDetails for Payment
    And User fill payment details
    And User Click on Continue Review
    Then User Navigate to OrderConfirmation Page

    Examples: 
      | Userid                          | Password  |
      #| syamsubhashtadavarthy@gmail.com | depo@123  |
      | syamsubhashtadavarthi@gmail.com | Depot@123 |
