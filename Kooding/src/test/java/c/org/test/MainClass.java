package c.org.test;



import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;


import a.org.base.BaseClass;

public class MainClass extends BaseClass
{
	@BeforeClass
	public void setup()
	{
		initializeDriver("chrome",5);
		websiteLaunch("https://www.kooding.com/");
	}
	
	
	
	@AfterClass
	public void close()
	{
		toQuite();
	}
	

}
