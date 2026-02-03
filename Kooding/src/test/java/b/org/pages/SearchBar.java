package b.org.pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import a.org.base.BaseClass;

public class SearchBar extends BaseClass
{
	public SearchBar(WebDriver driver)
	{
		this.driver = driver;
		PageFactory.initElements(driver, this);
	}
	
	@FindBy(id="mainsearch")
	public WebElement search_visible;
	
	@FindBy(xpath="//a[contains(text(),'trench ')]")
	public WebElement auto_sugtn;
	
	
	@FindBy(id="close-search-desktop")
	public WebElement search_close;
	
	@FindBy(id="ms-suggested-drop")
	public WebElement sug_check;
	
	@FindBy(xpath="//div[@class='products-wrapper main']")
	public WebElement no_product;
	
	@FindBy(xpath="//div[contains(text(),'(394 items)')]")
	public WebElement brand;
	
	@FindBy(id="sendsearch")
	public WebElement clk_search;
	
	@FindBy(xpath="//div[@class='footer-footing']")
	public WebElement scrl_footer;
	
	
	
	
	
}
