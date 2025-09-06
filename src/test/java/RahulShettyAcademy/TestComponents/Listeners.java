package RahulShettyAcademy.TestComponents;

import java.io.IOException;

import org.openqa.selenium.WebDriver;
import org.testng.ISuiteResult;
import org.testng.ITestListener;
import org.testng.ITestResult;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.Status;

import RahulShettyAcademy.resources.ExtentreportNG;

import org.testng.ITestContext;

public class Listeners extends BaseTest implements ITestListener{
	
	//ITestListener : An interface provided by TestNG which listens about your test results.
		ExtentTest test;
		ExtentReports extent =ExtentreportNG.getReportObject();
		ThreadLocal <ExtentTest>extentTest =new ThreadLocal<ExtentTest>(); //Thread Safe
		//Thread Safe Means - Even if you run concurrently, each object creation has it's own thread, 
		// So it won't interrupt the other overriding variable.
		
		@Override
		public void onTestStart(ITestResult result) {
			
			test=extent.createTest(result.getMethod().getMethodName());
			extentTest.set(test); //Assign unique thread id while execution
		}
		
		@Override
		public void onTestSuccess(ITestResult result) {
			
			test.log(Status.PASS, "Test Passed successfully");
		}
		
		@Override
		public void onTestFailure(ITestResult result) {
			//On Test Failure - Error will also be stored in the variable -result
			//So, If you do - getThrowable() -Error will be printed in the report.
			extentTest.get().fail(result.getThrowable());
			
			try {
				driver=(WebDriver) result.getTestClass().getRealClass().getField("driver").get(result.getInstance());
//.getTestClass() -Will go to testNG.xml and get the class which need to be executed. Then .getRealClass() -Will go to the real class.
//.getField("driver") -Then get the driver field.
				} 
			catch (Exception e1) 
				{
				// TODO Auto-generated catch block
				e1.printStackTrace();
				}	
			
			//Screenshot -Attach it to reports. Whenever testcase fails, you need to attach screenshot
			String filepath =null;
			try {
				filepath = getScreenshot(result.getMethod().getMethodName(),driver);
			} 
			catch (IOException e) {
				
				e.printStackTrace();
			}
			extentTest.get().addScreenCaptureFromPath(filepath,result.getMethod().getMethodName());
		}
		
		@Override
		public void onTestSkipped(ITestResult result) {
			test.log(Status.SKIP, "!!! Test Skipped !!!");
		}
		
		@Override
		public void onFinish(ITestContext context) {
			
			//On Completion of TestCase Execution -Make sure reports get generated.
			extent.flush();
			
		}
		
		

}
