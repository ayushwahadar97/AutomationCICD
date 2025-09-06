package RahulShettyAcademy.stepDefinitions;

import java.io.IOException;
import java.util.List;

import org.openqa.selenium.WebElement;
import org.testng.Assert;

import RahulShettyAcademy.TestComponents.BaseTest;
import RahulShettyAcademy.pageobjects.CartPage;
import RahulShettyAcademy.pageobjects.CheckoutPage;
import RahulShettyAcademy.pageobjects.ConfirmationPage;
import RahulShettyAcademy.pageobjects.LandingPage;
import RahulShettyAcademy.pageobjects.ProductCatalogue;
import io.cucumber.java.en.And;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;

public class StepDefinitionImplementation extends BaseTest{
	
	public LandingPage landingpage;
	public ProductCatalogue prodcat;
	public ConfirmationPage confirmpage;
	public CheckoutPage checkoutpage;
	public CartPage cart;
	
	@Given("I landed on Ecommerce Page")
	public void I_landed_on_Ecommerce_Page() throws IOException {
		
		landingpage=launchApplication();
	}	
	
	
	@Given("^Logged in with Username (.+) and Password (.+)$")
	public void logged_in_username_password(String username ,String password)
	{
		prodcat=landingpage.loginApplication(username,password);	

	}
	
	@When("^I add the product (.+) to Cart$")
	public void add_prod_to_cart(String prodName) throws InterruptedException
	{
		List<WebElement> products=prodcat.getProductList();
		prodcat.addProductToCart(prodName);
	}
	
	@And("^Checkout (.+) and submit the order$")
	public void checkout_and_submitorder(String prodName)
	{
		cart=prodcat.goToCart();
		 
		Boolean m=cart.VerifyProductDisplay(prodName);
		Assert.assertTrue(m);
		checkoutpage=cart.goToCheckout();
		
		checkoutpage.selectCountry("India");
		confirmpage=checkoutpage.submitorder();
	}
	 
	 @Then("{string} message is displayed on confirmation page.")
	 public void msg_displayed(String string)
	 {
		 String confirm_msg=confirmpage.getConfirmationMessage();
			Assert.assertTrue(confirm_msg.equalsIgnoreCase( string));
			System.out.println("done1k");
			driver.close();
	 }
	 
	 @Then("{string} message is displayed")
	 public void message_is_displayed(String expectedMessage) 
	 {
	     String actualMessage = landingpage.getErrorMessage();
	     Assert.assertEquals(actualMessage, expectedMessage);
	 }
	 
}
