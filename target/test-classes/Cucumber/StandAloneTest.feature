@tag
Feature: Purchase the order from Ecommerce Website
	
	Background: 
	Given I landed on Ecommerce Page
	 
  @Regression
  Scenario Outline: Positive Test of Submitting the order
    Given Logged in with Username <Name> and Password <Password>
    When I add the product <prodName> to Cart
    And Checkout <prodName> and submit the order
    Then "Thankyou for the order." message is displayed on confirmation page.

    Examples: 
      | Name  										| Password 		| prodName    |
      | wahadar.ayush99@gmail.com | Ayush@12345 | ZARA COAT 3 |
