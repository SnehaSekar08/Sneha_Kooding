package c.org.test;

import org.testng.IRetryAnalyzer;
import org.testng.ITestResult;

public class RetryAnalyzer implements IRetryAnalyzer
{

	int min = 0, max =2;
	public boolean retry(ITestResult result) 
	{
		if(min<max)
		{
			min++;
			return true;
		}
		return false;
	}


}
