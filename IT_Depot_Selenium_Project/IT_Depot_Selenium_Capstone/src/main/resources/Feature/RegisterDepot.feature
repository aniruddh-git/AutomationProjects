@ITDepot
Feature: Checking the Register Functionality

  @InvalidRegistration
  Scenario Outline: Registration with invalidata
    Given User Open the Depot form
    And User click on loginhere button
    When User click on here button
    And Enter the <name> and <phoneno> and <gmail> and <IPassword> and <Cpassword> in the textboxes
    And Click on Register
    Then User Should not Navigate to DepotPage

    Examples: 
      | name    | phoneno  | gmail     | IPassword | Cpassword  |
      | rararra | 93479345 | frontpart | qwertyuio | qwertyuiop |

  @Registration
  Scenario Outline: Registration for User with Validdata
    Given User Open the ITDepot Browser
    And User Click on Loginbutton
    When User Click on Register button
    And Enter the <Uname> and <phoneNo> and <email> and <password> and <confrimpassword> in the textboxes
    And User Should Click on Register
    And User Navigate to Homepage
    Then User Quit the ITDepotpage

    Examples: 
      | Uname   | phoneNo    | email          | password | confrimpassword |
      | khan | 8374349865 | anniys@gmail.com | qwerfdsa | qwerfdsa |
