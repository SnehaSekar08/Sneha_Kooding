package b.org.pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import a.org.base.BaseClass;

public class AddToBag extends BaseClass
{
	WebDriver driver;
	public AddToBag(WebDriver driver)
	{
		this.driver = driver;
		PageFactory.initElements(driver, this);
	}

	
	@FindBy(xpath="//img[@alt='LEESLE Unisex Hanbok Gogori Jeogori']")
	public WebElement prod_1;
	
	@FindBy(xpath="(//div[@class='arrow-wrapper'])[3]")
	public WebElement prod_1_clr_dd;
	
	@FindBy(xpath="//span[@class='lab']")
	public WebElement prod_1_clr;
	
	@FindBy(xpath="(//div[@class='os-label'])[4]")
	public WebElement prod_1_size_dd;
	
	@FindBy(xpath="(//span[@class='lab'])[4]")
	public WebElement prod_1_size;
	
	@FindBy(id="checkout_0")
	public WebElement prod_1_btn;
	
	@FindBy(xpath="//img[@data-name='Hanbok Sheer Jeogori Black']")
	public WebElement prod_2;
	
	@FindBy(xpath="(//div[@class='arrow-wrapper'])[3]")
	public WebElement prod_2_clr_dd;
	
	@FindBy(xpath="//span[@class='lab']")
	public WebElement prod_2_clr;
	
	@FindBy(xpath="(//div[@class='os-label'])[4]")
	public WebElement prod_2_size_dd;
	
	@FindBy(xpath="(//span[@class='lab'])[4]")
	public WebElement prod_2_size;

	@FindBy(id="checkout_0")
	public WebElement prod_2_btn;
	
	@FindBy(xpath="//div[text()='Added to bag!']")
	public WebElement added_msg;
	
	@FindBy(id="cart-link")
	public WebElement cart_link;
	
	@FindBy(xpath="//a[@data-action='remove']")
	public WebElement remove;
	
	@FindBy(id="mainsearch")
	public WebElement search_visible;
	
	@FindBy(id="sendsearch")
	public WebElement clk_search;

	
	
	
}
