Feature: Log in functionality

Scenario: User can log in
  Given user is on login page
  When user inputs username "standard_user"
  And user inputs password "secret_sauce"
  And user clicks on Login
  Then user is logged in

Scenario: User can add products to the cart
  Given user is on inventory page
  When user clicks on Add to cart
  Then product is added to the cart

  Scenario: User can log out
    Given user is on inventory page
    When user clicks on burger button
    And user clicks on Logout button
    Then user is logged out
