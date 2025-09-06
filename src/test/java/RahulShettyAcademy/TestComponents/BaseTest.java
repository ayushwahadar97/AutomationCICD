package RahulShettyAcademy.TestComponents;

import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.time.Duration;
import java.util.HashMap;
import java.util.List;
import java.util.Properties;

import org.apache.commons.io.FileUtils;
import org.openqa.selenium.Dimension;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.firefox.FirefoxOptions;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;

import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.ObjectMapper;

import RahulShettyAcademy.pageobjects.LandingPage;
import io.github.bonigarcia.wdm.WebDriverManager;

public class BaseTest {
		
	public WebDriver driver;
	public LandingPage lp;
	public WebDriver initializeDriver() throws IOException
	{	
		//Properties Class
		Properties prop=new Properties();
		FileInputStream fis=new FileInputStream(System.getProperty("user.dir")+"//src//main//java//RahulShettyAcademy//resources//GlobalData.properties");
		
		prop.load(fis);
		
		//While Setting global Parameters using Maven and update Test at Runtime
		String browserName=System.getProperty("browser")!=null?System.getProperty("browser"):prop.getProperty("browser");
		
		prop.getProperty("browser");
		
		if(browserName.contains("chrome"))
		{	
			//Running in headless mode
			ChromeOptions options=new ChromeOptions();
			WebDriverManager.chromedriver().setup();
			if(browserName.contains("headless"))
			{
			options.addArguments("headless");
			}
		
			
		//ChromeDriver will be automatically downloaded into your system based upon your chromedriver version.
		driver =new ChromeDriver(options);
		//RUn in Full Screen mode -Dimension is given according to full screen mode.
		driver.manage().window().setSize(new Dimension(1440,900));
		}
		else if(browserName.equalsIgnoreCase("firefox"))
		{		
			//"C:\\Users\\awahadar\\Desktop\\QA\\2_UI Automation\\chromedriver-win64\\chromedriver-win64\\chromedriver.exe";
			FirefoxOptions options = new FirefoxOptions();
			options.setBinary("C:\\Program Files\\Mozilla Firefox\\firefox.exe"); 
			 driver = new FirefoxDriver(options);
		}
		else if(browserName.equalsIgnoreCase("edge"))
		{	
			//Edge --Write code to envoke it
			driver =new EdgeDriver();
		}
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(30));
		driver.manage().window().maximize();
		return driver;
	}
	
	//Reading JSON -------------------
	
	public List<HashMap<String, String>> getJsonDataToMap(String filepath) throws IOException
	{	
		//Reading Json to String
		String jsonContent=FileUtils.readFileToString(new File(filepath),
				StandardCharsets.UTF_8);
		
		//StandardCharsets.UTF_8 -Encoding format in which JSON will be converted to string 
		
		// String to HashMap Jackson Databind
		
		ObjectMapper mapper=new ObjectMapper();
		
		//List<HashMap<String,String>> - We are saying our Convert our JSON to HashMaps and take it in the form of list.
		
		List<HashMap<String,String>> data =mapper.readValue(jsonContent, new TypeReference<List<HashMap<String,String>>>(){
		});
		return data;
	}
	//-------------------------------------
	
	//Screenshot
	public String getScreenshot(String testcasename, WebDriver driver) throws IOException
	{
		TakesScreenshot ts=(TakesScreenshot) driver;
		File source=ts.getScreenshotAs(OutputType.FILE);
		File file=new File(System.getProperty("user.dir") +"//reports//" +testcasename+".png");
		FileUtils.copyFile(source, file);
		return System.getProperty("user.dir") +"//reports//" +testcasename+".png";
	}
	
	
	@BeforeMethod(alwaysRun=true)
		public LandingPage launchApplication() throws IOException
		{
			driver=initializeDriver();
			lp=new LandingPage(driver);
			lp.goTo();
			return lp;
		}
	
	@AfterMethod(alwaysRun=true)
	public void  tearDown()
	{
		driver.close();
	}
	}

