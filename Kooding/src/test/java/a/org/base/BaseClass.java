package a.org.base;

import java.awt.AWTException;
import java.awt.Robot;
import java.awt.event.KeyEvent;
import java.util.concurrent.TimeUnit;

import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import io.github.bonigarcia.wdm.WebDriverManager;

public class BaseClass 
{
	protected WebDriver driver;
	protected JavascriptExecutor js;
	protected WebDriverWait wait;
	protected Robot r;
	
	
	public void initializeDriver(String browser_name,int sec)
	{
		if(browser_name.equalsIgnoreCase("chrome"))
		{
			WebDriverManager.chromedriver().setup();
			driver = new ChromeDriver();
			driver.manage().window().maximize();
			driver.manage().timeouts().implicitlyWait(sec, TimeUnit.SECONDS);
		}
		else if(browser_name.equalsIgnoreCase("edge"))
		{
			WebDriverManager.edgedriver().setup();
			driver = new EdgeDriver();
			driver.manage().window().maximize();
			driver.manage().timeouts().implicitlyWait(sec, TimeUnit.SECONDS);
		}
	}
	
	
	
	public void websiteLaunch(String url)
	{
		driver.get(url);
	}
	
	
	
	public void windowMaximize()
	{
		driver.manage().window().maximize();
	}
	
	
	public boolean visibilityCheck(WebElement ref)
	{
		return ref.isDisplayed();
	}
	
	public boolean enableCheck(WebElement ref)
	{
		boolean enable = ref.isEnabled();
		if(enable)
		{
			ref.click();
		}
		return enable;
	}
	
	
	public void selectedCheck(WebElement ref)
	{
		boolean selected = ref.isSelected();
		if(selected)
		{
			ref.click();
		}
		else
		{
			ref.click();
		}
	}
	
	
	public static String passValue(WebElement ref,String value)
	{
		ref.sendKeys(value);
		return value;
	}
	
	public boolean clickExecutor(WebElement ref)
	{
		try 
		{
		js = (JavascriptExecutor)driver;
		js.executeScript("arguments[0].click()", ref);
		return true;
		}
		catch(Exception e)
		{
			return false;
		}
	}
	
	public void toQuite()
	{
		driver.quit();
	}
	
	public void navigationCommand(String action)
	{
		if(action.equalsIgnoreCase("refresh"))
		{
			driver.navigate().refresh();
		}
		else if(action.equalsIgnoreCase("forward"))
		{
			driver.navigate().forward();
		}
		else if(action.equalsIgnoreCase("back"))
		{
			driver.navigate().back();
		}
	}
	
	public String getAttribute(WebElement ref, String attribute)
	{
		return ref.getAttribute(attribute);
	}
	
	public boolean clicking(WebElement ref)
	{
		try {
			ref.click();
			return true;
		}
		catch(Exception e)
		{
			return false;
		}
		
		
		
		
	}
	
	public String getmsg(WebElement ref)
	{
		return ref.getText();
	}
	
	public void logOut(WebElement ref,WebElement ref_logout)
	{
		if(ref.isDisplayed())
		{
			Actions act = new Actions (driver);
			act.moveToElement(ref).perform();
			ref_logout.click();
		}
	}
	
	public WebElement expliWait(WebElement ref,int sec)
	{
		wait = new WebDriverWait(driver,sec);
		return wait.until(ExpectedConditions.visibilityOf(ref));
	}
	
	public String curent_url()
	{
		return driver.getCurrentUrl();
	}
	
	public boolean scrollDown(WebElement ref)
	{
		try 
		{
		js = (JavascriptExecutor)driver;
		js.executeScript("arguments[0].scrollIntoView(true)",ref);
		return true;
		}
		catch(Exception e)
		{
			return false;
		}
	}
	
	public void keyboardAction() throws AWTException
	{
		r = new Robot();
		r.keyPress(KeyEvent.VK_ENTER);				
	}
	
	

}


