package b.org.pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import a.org.base.BaseClass;

public class SignInPage extends BaseClass 
{
	public SignInPage(WebDriver driver)
	{
		this.driver = driver;
		PageFactory.initElements(driver, this);
	}
	
	@FindBy(xpath="//a[contains(text(),'Sign In / ')]")
	public WebElement signuptext;
	
	@FindBy(xpath="//div[@class='signin-wrapper']")
	public WebElement req_field;
	
	@FindBy(id="user-login")
	public WebElement email;
	
	@FindBy(id="user-pass")
	public WebElement psw;
	
	@FindBy(xpath="(//input[@type='checkbox'])[4]")
	public WebElement keep_check;
	
	@FindBy(xpath="//button[@type='submit']")
	public WebElement submit_btn;
	
	@FindBy(xpath="//a[@title='Forgot your password?']")
	public WebElement forget_psw;
	
	@FindBy(id="forgot-pass-email")
	public WebElement forget_email;
	
	@FindBy(xpath="(//button[@type='button'])[3]")
	public WebElement send_btn;
	
	@FindBy(xpath = "//a[@class='account']")
	public WebElement account;
	
	@FindBy(xpath = "//a[contains(text(),'Sign Out')]")
	public WebElement sign_out;
	
	@FindBy(xpath = "//div[text()='Please enter a valid email.']")
	public WebElement email_err;
	
	@FindBy(xpath = "//div[contains(text(),'Please fill in all required fields.')]")
	public WebElement email_req_err;
	
	@FindBy(xpath = "//div[contains(text(),'Sorry email or password incorrect.')]")
	public WebElement psw_err;
	
	@FindBy(xpath = "//div[@class='email-sent success']")
	public WebElement forget_succ;
	
	@FindBy(xpath = "//div[text()='Please enter an email address.']")
	public WebElement forget_email_req;
	
	@FindBy(xpath = "//div[contains(text(),'Sorry email or password incorrect.')]")
	public WebElement invalid_email_err;
	
	
	
	
	
	
}
