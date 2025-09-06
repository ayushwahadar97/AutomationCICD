package RahulShettyAcademy.pageobjects;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import RahulShettyAcademy.AbstractComponents.AbstractComponents;

public class LandingPage extends AbstractComponents{
	
	WebDriver driver;
	
	public LandingPage(WebDriver driver) {
		//initialization
		super(driver); //Sending driver scope to AbstractComponents
		this.driver=driver;
		PageFactory.initElements(driver, this);
	}
	
	//PageFactory
	
	@FindBy(id="userEmail")
	WebElement userEmailid;
	// WebElement userEmail=driver.findElement(By.id("userEmail"));
	
	@FindBy(id="userPassword")
	WebElement userPass;
	
	@FindBy(id="login")
	WebElement submit;
	
	@FindBy(css="div[aria-label='Incorrect email or password.']")
	WebElement errorMessage;
	
	public ProductCatalogue loginApplication(String email,String pass )
	{
		userEmailid.sendKeys(email);
		userPass.sendKeys(pass);
		submit.click();
		ProductCatalogue prodcat=new ProductCatalogue(driver);
		return prodcat;
	}
	
	public void goTo()
	{
		driver.get("https://rahulshettyacademy.com/client");
	}
	public String getErrorMessage()
	{	
		waitForWebElementToAppear(errorMessage);
		return errorMessage.getText(); 
	}
	
	
	
	
	

}
