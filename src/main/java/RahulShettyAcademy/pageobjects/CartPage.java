package RahulShettyAcademy.pageobjects;

import java.util.List;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import RahulShettyAcademy.AbstractComponents.AbstractComponents;

public class CartPage extends AbstractComponents{
	
	WebDriver driver;

	public CartPage(WebDriver driver) {
		super(driver);
		this.driver=driver;
		PageFactory.initElements(driver, this);
	}
	 @FindBy(css=".totalRow button")
	 WebElement checkoutEle;
	 
	 @FindBy(css=".cartSection h3")
	private List <WebElement> cartProducts;
	 
	 public boolean VerifyProductDisplay(String productName)
	 {	
		 Boolean match=cartProducts.stream().anyMatch(cp->cp.getText().equalsIgnoreCase(productName));
		return match; 
	 }
	 
	 public CheckoutPage  goToCheckout()
	 {
		 checkoutEle.click(); 
		 return new CheckoutPage(driver);
	 }

	private CheckoutPage CheckoutPage() {
		// TODO Auto-generated method stub
		return null;
	}

	
	 
	 

}
