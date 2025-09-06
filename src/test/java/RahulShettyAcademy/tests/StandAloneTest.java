package RahulShettyAcademy.tests;

import java.io.File;
import java.io.IOException;
import java.time.Duration;
import java.util.HashMap;
import java.util.List;

import org.apache.commons.io.FileUtils;
import org.openqa.selenium.By;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Action;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

import RahulShettyAcademy.TestComponents.BaseTest;
import RahulShettyAcademy.pageobjects.CartPage;
import RahulShettyAcademy.pageobjects.CheckoutPage;
import RahulShettyAcademy.pageobjects.ConfirmationPage;
import RahulShettyAcademy.pageobjects.LandingPage;
import RahulShettyAcademy.pageobjects.OrderPage;
import RahulShettyAcademy.pageobjects.ProductCatalogue;
import io.github.bonigarcia.wdm.WebDriverManager;

public class StandAloneTest extends BaseTest{
	String productname="ZARA COAT 3";
	
	@Test(dataProvider="getData", groups= {"Purchase"})
	public void submitorder(HashMap<String,String> input) throws IOException, InterruptedException
	{
		
		ProductCatalogue pc=lp.loginApplication(input.get("email"), input.get("pass"));	
		List<WebElement> products=pc.getProductList();
		pc.addProductToCart(input.get("prod"));
		CartPage cart=pc.goToCart();
		 
		Boolean m=cart.VerifyProductDisplay(input.get("prod"));
		Assert.assertTrue(m);
		CheckoutPage cp=cart.goToCheckout();
		
		cp.selectCountry("India");
		ConfirmationPage confirmpage=cp.submitorder();
		String confirm_msg=confirmpage.getConfirmationMessage();
		Assert.assertTrue(confirm_msg.equalsIgnoreCase("Thankyou for the order."));
		System.out.println("done");
	}
	// To verify -ZARA COAT 3 is displaying in orders page.
	//Orders
	@Test(dependsOnMethods={"submitorder"})
	public void OrderHistoryTest()
	{
		ProductCatalogue pc=lp.loginApplication("wahadar.ayush99@gmail.com", "Ayush@12345");
		OrderPage OP1=pc.goToOrdersPage();
		Assert.assertTrue(OP1.VerifyOrderDisplay(productname));
		System.out.println("done1");
		
	}
	
	
	
	@DataProvider
	public Object[][] getData() throws IOException
	{
	List<HashMap<String,String>> d=getJsonDataToMap(System.getProperty("user.dir")+"//src//test//java//RahulShettyAcademy//data//PurchaseOrder.json");
	
	return new Object[][] {{d.get(0)},{d.get(1)}};
	}
	
// ----------------------------------------------------------------------------------------------------------
//							HOW TO TAKE INPUT USING HASHMAP
//----------------------------------------------------------------------------------------------------------	
//	@DataProvider
//	public Object[][] getData()
//	{
//	 	HashMap <String,String> map=new HashMap <String,String>();
//		map.put("email", "wahadar.ayush99@gmail.com");
//		map.put("pass","Ayush@12345");
//		map.put("prod","ZARA COAT 3");
//		
//		HashMap <String,String> map1=new HashMap <String,String>();
//		map.put("email", "shatyam@gmail.com");
//		map.put("pass","Shatyam@123");
//		map.put("prod","ZARA COAT 3");
//		return new Object[][] {{map},{map1}};	
//	}
// ----------------------------------------------------------------------------------------------------------
// 								HOW TO TAKE INPUT NORMALLY
// ----------------------------------------------------------------------------------------------------------	
//	@DataProvider
//	public Object[][] getData()
//	{
//		return new Object[][] {{"wahadar.ayush99@gmail.com"},{"Ayush@12345"},{"ZARA COAT 3"},{"shatyam@gmail.com"},{"Shatyam@123"},{"ZARA COAT 3"}};
//	}
	
}
