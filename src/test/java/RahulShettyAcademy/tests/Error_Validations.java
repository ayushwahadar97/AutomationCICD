package RahulShettyAcademy.tests;

import java.io.IOException;
import java.time.Duration;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Action;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import org.testng.annotations.Test;

import RahulShettyAcademy.TestComponents.BaseTest;
import RahulShettyAcademy.TestComponents.RetryFailedTestCases;
import RahulShettyAcademy.pageobjects.CartPage;
import RahulShettyAcademy.pageobjects.CheckoutPage;
import RahulShettyAcademy.pageobjects.ConfirmationPage;
import RahulShettyAcademy.pageobjects.LandingPage;
import RahulShettyAcademy.pageobjects.ProductCatalogue;
import io.github.bonigarcia.wdm.WebDriverManager;

public class Error_Validations extends BaseTest{
		
	@Test(groups= {"Error"},retryAnalyzer=RetryFailedTestCases.class)
	public void LoginErrorValidations() throws IOException, InterruptedException
	{
		String productname="ZARA COAT 3";
		ProductCatalogue pc=lp.loginApplication("wahadar.ayush99@gmail.com", "IamwrongPassword");
		Assert.assertEquals("Incorrect email or password.", lp.getErrorMessage());
	}
	@Test
	public void ProductErrorValidations() throws IOException, InterruptedException
	{
		String productname="ZARA COAT 3";
		ProductCatalogue pc=lp.loginApplication("ayushwahadar978@gmail.com", "Ayush@12345");
		
		List<WebElement> products=pc.getProductList();
		pc.addProductToCart(productname);
		CartPage cart=pc.goToCart();
		 
		Boolean m=cart.VerifyProductDisplay("ZARA COAT 33");
		Assert.assertFalse(m);
	}
}
