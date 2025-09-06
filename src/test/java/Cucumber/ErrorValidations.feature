
@tag
Feature: Error Validations 
	
	 
  @ErrorValidation
  Scenario Outline: Errror validations
  	Given I landed on Ecommerce Page
    Given Logged in with Username <Name> and Password <Password>
    Then "Incorrect email or password." message is displayed

    Examples: 
      | Name  										| Password 		 | 
      | wahadar.ayush99@gmail.com | Ayush@12345E | 
