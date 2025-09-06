package RahulShettyAcademy.pageobjects;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;

import RahulShettyAcademy.AbstractComponents.AbstractComponents;

public class ProductCatalogue extends AbstractComponents{
	
	WebDriver driver;
	
	public ProductCatalogue(WebDriver driver) {
		//initialization
		super(driver);
		this.driver=driver;
		PageFactory.initElements(driver, this);
	}
	
	//PageFactory
	
	@FindBy(css=".mb-3")
	List<WebElement> products;
	//List<WebElement> products=driver.findElements(By.cssSelector(".mb-3"));
	@FindBy(css=".ng-animating")
	WebElement spinner;
	
	By prod=By.cssSelector(".mb-3");
	By addToCart=By.cssSelector(".card-body button:last-of-type");
	By ProductAddedToCart=By.cssSelector("#toast-container");
	
	public List<WebElement> getProductList()
	{	
		waitForElementToAppear(prod);
		return products;
	}
	public WebElement getProductName(String prodName)
	{
			WebElement prod=getProductList().stream().filter(p ->p.findElement(By.xpath("//h5/b")).getText().equals(prodName)).findFirst().orElse(null);
			return prod;
	}
	public void addProductToCart(String product99) throws InterruptedException
	{
		
		WebElement prod1=getProductName(product99);
		prod1.findElement(addToCart).click();
		waitForElementToDisAppear(spinner);
		waitForElementToAppear(ProductAddedToCart);
		
	}
	
	
	
	
	

}
