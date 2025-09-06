package RahulShettyAcademy.TestComponents;

import org.testng.IRetryAnalyzer;
import org.testng.ITestResult;

public class RetryFailedTestCases implements IRetryAnalyzer{

	//Whenever test fails, After reporting to the extent report. It will also come to this block and check do I have to rerun again
	
	int count=0;
	int maxTry=1;
	@Override
	public boolean retry(ITestResult result) {
		
		if(count<maxTry)
		{	
			count++;
			return true;
		}
		return false;
	}
	

}
