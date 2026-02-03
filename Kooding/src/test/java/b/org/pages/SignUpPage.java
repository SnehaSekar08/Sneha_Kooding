package b.org.pages;


import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.FindBys;
import org.openqa.selenium.support.PageFactory;

import a.org.base.BaseClass;

public class SignUpPage extends BaseClass
{
	WebDriver driver;
	public SignUpPage(WebDriver driver)
	{
		this.driver = driver;
		PageFactory.initElements(driver, this);
	}
	
	@FindBy(xpath="//a[contains(text(),'Sign In / ')]")
	public WebElement signuptext;
	
	@FindBy(xpath="//span[@class='signup-title']")
	public WebElement signuptxtclk;
	
	@FindBy(id="formSignUp")
	public WebElement reqField;
	
	@FindBy(xpath="//input[@placeholder='First Name']")
	public WebElement f_name;
	
	@FindBy(xpath="//input[@name='last_name']")
	public WebElement l_name;
	
	@FindBys
	({
		@FindBy(xpath="(//input[@type='email'])[2]"),
		@FindBy(xpath="(//input[@name='email'])[2]")
	})
	public WebElement mail;
	
	@FindBys
	({
		@FindBy(xpath="(//input[@type='password'])[2]"),
		@FindBy(xpath="(//input[@name='password'])[2]")
	})
	public WebElement psw;
	
	@FindBy(xpath="//input[@name='dob']")
	public WebElement dob;
	
	@FindBy(xpath="(//input[@value='1'])[7]")
	public WebElement gender_f;
	
	@FindBy(xpath="(//input[@type='checkbox'])[5]")
	public WebElement comun_uncheck;
	
	@FindBy(xpath="(//input[@type='checkbox'])[6]")
	public WebElement signin_uncheck;
	
	@FindBy(xpath="(//button[@type='submit'])[2]")
	public WebElement submit_btn;
	
	@FindBy(xpath = "//a[@class='account']")
	public WebElement account;
	
	@FindBy(xpath = "//a[contains(text(),'Sign Out')]")
	public WebElement sign_out;
	
	@FindBy(xpath = "//div[contains(text(),'First name is ')]")
	public WebElement f_name_err_msg;
	
	@FindBy(xpath = "//div[contains(text(),'Last name is')]")
	public WebElement l_name_err_msg;
	
	@FindBy(xpath = "//div[contains(text(),'Please enter a valid ')]")
	public WebElement email_err_msg;
	
	@FindBy(xpath="//div[contains(text(),'Please fill in all required ')]")
	public WebElement email_fill_err_msg;
	
	@FindBy(xpath=("//div[text()='Password must have at least 6 characters.']"))
	public WebElement psw_err_msg;		
	
	@FindBy(xpath="//div[contains(text(),'Please enter a valid ')]")
	public WebElement dob_err_msg;
	
	
	public boolean visibletxt()
	{
		return visibilityCheck(signuptext);
	}
	public boolean clicktext()
	{
		return enableCheck(signuptext);	
	}
	public boolean signupclk()
	{
		return enableCheck(signuptxtclk);
	}
	public boolean reqField()
	{
		return visibilityCheck(reqField);
	}
	
	

}

