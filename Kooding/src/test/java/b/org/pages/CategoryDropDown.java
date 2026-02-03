package b.org.pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import a.org.base.BaseClass;

public class CategoryDropDown extends BaseClass
{
	public CategoryDropDown(WebDriver driver)
	{
		this.driver = driver;
		PageFactory.initElements(driver, this);
	}
	
	@FindBy(xpath="//div[@class='options-sel']")
	public WebElement ddvisible;
	
	@FindBy(xpath="(//span[text()='All'])[2]")
	public WebElement placeholder_check;
	
	@FindBy(id="mainsearch")
	public WebElement search_bar;
	
	@FindBy(xpath="//span[text()='Men']")
	public WebElement men_cat;
	
	@FindBy(xpath="//span[text()='Women']")
	public WebElement women_cat;
	
	@FindBy(xpath="//span[text()='Beauty']")
	public WebElement beauty_cat;

	@FindBy(xpath="//span[text()='Kids']")
	public WebElement kid_cat;
	
	@FindBy(id="sendsearch")
	public WebElement go_search;

	@FindBy(xpath="(//a[text()='Men'])[7]")
	public WebElement men_msg;
	
	@FindBy(xpath="(//a[text()='Women'])[5]")
	public WebElement fem_msg;
	
	@FindBy(xpath="(//a[text()='Beauty'])[5]")
	public WebElement beauty_msg;
	
	@FindBy(xpath="(//a[text()='Kids'])[5]")
	public WebElement kid_msg;
	
	@FindBy(id="close-search-desktop")
	public WebElement search_close;
	
}
